#version 330

layout(std140) uniform FragmentCustomUniforms
{
    int gradientFill;
    int gradientType;
    int useGradientTransform;
    int stopCount;
    vec4 stopColors[64];
    float stopOffsets[64];
    float gradientAngle;
    mat3 paintTransform;
    float bloomIntensity;
    vec3 glowColor;
    float chromaticGlow;
    float sourceAlpha;
    float contentAmount;
    float bloomBehindContent;
    float haloFromCoverage;
} _169;

uniform sampler2D Sampler0;
uniform sampler2D Sampler1;

in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

float _25(vec2 _23, mat3 _24)
{
    vec2 _98 = (_24 * vec3(_23, 1.0)).xy;
    return length(_98);
}

float _29(vec2 _27, mat3 _28)
{
    vec2 _110 = (_28 * vec3(_27, 1.0)).xy;
    return fract((atan(_110.y, _110.x) / 6.283185482025146484375) + 1.0);
}

float _33(vec2 _31, mat3 _32)
{
    vec2 _129 = abs((_32 * vec3(_31, 1.0)).xy);
    return _129.x + _129.y;
}

float _21(vec2 _19, mat3 _20)
{
    return (_20 * vec3(_19, 1.0)).x;
}

float _13(vec2 _11, float _12)
{
    vec2 _56 = _11 - vec2(0.5);
    vec2 _61 = vec2(cos(_12), sin(_12));
    float _67 = max(abs(_61.x) + abs(_61.y), 9.9999997473787516355514526367188e-06);
    return (dot(_56, _61) / _67) + 0.5;
}

vec4 _42(float _39, int _40, int _41)
{
    float _145 = clamp(_39, 0.0, 1.0);
    if (_41 <= 0)
    {
        return vec4(1.0);
    }
    bool _159 = _41 == 1;
    bool _176;
    if (!_159)
    {
        _176 = _145 <= _169.stopOffsets[_40];
    }
    else
    {
        _176 = _159;
    }
    if (_176)
    {
        return _169.stopColors[_40];
    }
    float _227;
    for (int _185 = 0; _185 < 63; _185++)
    {
        if (_185 >= (_41 - 1))
        {
            break;
        }
        int _201 = _40 + _185;
        float _205 = _169.stopOffsets[_201];
        float _209 = _169.stopOffsets[_201 + 1];
        if ((_145 >= _205) && (_145 <= _209))
        {
            if (_209 > _205)
            {
                _227 = (_145 - _205) / (_209 - _205);
            }
            else
            {
                _227 = 0.0;
            }
            float _223 = _227;
            return mix(_169.stopColors[_201], _169.stopColors[_201 + 1], vec4(_223));
        }
    }
    return _169.stopColors[(_40 + _41) - 1];
}

vec4 _46(vec2 _45)
{
    float _267;
    if (_169.gradientType == 2)
    {
        vec2 _269 = _45;
        mat3 _271 = _169.paintTransform;
        _267 = _25(_269, _271);
    }
    else
    {
        if (_169.gradientType == 3)
        {
            vec2 _283 = _45;
            mat3 _285 = _169.paintTransform;
            _267 = _29(_283, _285);
        }
        else
        {
            if (_169.gradientType == 4)
            {
                vec2 _295 = _45;
                mat3 _297 = _169.paintTransform;
                _267 = _33(_295, _297);
            }
            else
            {
                float _305;
                if (_169.useGradientTransform == 1)
                {
                    vec2 _308 = _45;
                    mat3 _310 = _169.paintTransform;
                    _305 = _21(_308, _310);
                }
                else
                {
                    vec2 _316 = _45;
                    float _318 = _169.gradientAngle;
                    _305 = _13(_316, _318);
                }
                _267 = _305;
            }
        }
    }
    float _323 = _267;
    int _325 = 0;
    int _326 = _169.stopCount;
    return _42(_323, _325, _326);
}

float _54(float _53)
{
    vec2 _343 = vec2(1.0) / vec2(textureSize(Sampler0, 0));
    float _355 = min(texture(Sampler0, texCoord - vec2(_343.x, 0.0)).w, texture(Sampler0, texCoord + vec2(_343.x, 0.0)).w);
    float _376 = min(texture(Sampler0, texCoord - vec2(0.0, _343.y)).w, texture(Sampler0, texCoord + vec2(0.0, _343.y)).w);
    return max(_53, min(_355, _376));
}

float _50(vec2 _49)
{
    return fract(52.98291778564453125 * fract(dot(_49, vec2(0.067110560834407806396484375, 0.005837149918079376220703125))));
}

void main()
{
    vec4 _402 = texture(Sampler1, texCoord);
    float _407 = max(max(_402.x, _402.y), _402.z);
    float _417 = mix(_407, _402.w, clamp(_169.haloFromCoverage, 0.0, 1.0));
    vec4 _426 = texture(Sampler0, texCoord);
    vec3 _434;
    if (_407 > 0.0)
    {
        _434 = _402.xyz / vec3(_407);
    }
    else
    {
        _434 = vec3(1.0);
    }
    vec3 _431 = _434;
    vec3 _449;
    if (_169.gradientFill == 1)
    {
        vec2 _452 = texCoord;
        _449 = _46(_452).xyz;
    }
    else
    {
        _449 = _169.glowColor;
    }
    vec3 _445 = _449;
    vec3 _462 = mix(_445, _431, vec3(clamp(_169.chromaticGlow, 0.0, 1.0)));
    float _471 = _426.w;
    if (_169.bloomBehindContent > 0.0)
    {
        float _480 = _471;
        _471 = _54(_480);
    }
    float _483 = mix(1.0, 1.0 - _471, clamp(_169.bloomBehindContent, 0.0, 1.0));
    vec3 _490 = (_426.xyz * _169.contentAmount) + (((_462 * _417) * _169.bloomIntensity) * _483);
    float _507 = _426.w * _169.sourceAlpha;
    if (max(max(max(_490.x, _490.y), _490.z), _507) < 0.0030000000260770320892333984375)
    {
        discard;
    }
    vec2 _532 = gl_FragCoord.xy;
    _490 = max(_490 + vec3((_50(_532) - 0.5) / 255.0), vec3(0.0));
    fragColor = vec4(_490, _507);
}

