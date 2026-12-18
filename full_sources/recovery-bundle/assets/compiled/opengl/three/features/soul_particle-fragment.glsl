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
} _161;

in vec2 fragCoord;
in vec4 vertexColor;
in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

float _25(vec2 _23, mat3 _24)
{
    vec2 _90 = (_24 * vec3(_23, 1.0)).xy;
    return length(_90);
}

float _29(vec2 _27, mat3 _28)
{
    vec2 _102 = (_28 * vec3(_27, 1.0)).xy;
    return fract((atan(_102.y, _102.x) / 6.283185482025146484375) + 1.0);
}

float _33(vec2 _31, mat3 _32)
{
    vec2 _121 = abs((_32 * vec3(_31, 1.0)).xy);
    return _121.x + _121.y;
}

float _21(vec2 _19, mat3 _20)
{
    return (_20 * vec3(_19, 1.0)).x;
}

float _13(vec2 _11, float _12)
{
    vec2 _48 = _11 - vec2(0.5);
    vec2 _53 = vec2(cos(_12), sin(_12));
    float _59 = max(abs(_53.x) + abs(_53.y), 9.9999997473787516355514526367188e-06);
    return (dot(_48, _53) / _59) + 0.5;
}

vec4 _42(float _39, int _40, int _41)
{
    float _137 = clamp(_39, 0.0, 1.0);
    if (_41 <= 0)
    {
        return vec4(1.0);
    }
    bool _151 = _41 == 1;
    bool _168;
    if (!_151)
    {
        _168 = _137 <= _161.stopOffsets[_40];
    }
    else
    {
        _168 = _151;
    }
    if (_168)
    {
        return _161.stopColors[_40];
    }
    float _219;
    for (int _177 = 0; _177 < 63; _177++)
    {
        if (_177 >= (_41 - 1))
        {
            break;
        }
        int _193 = _40 + _177;
        float _197 = _161.stopOffsets[_193];
        float _201 = _161.stopOffsets[_193 + 1];
        if ((_137 >= _197) && (_137 <= _201))
        {
            if (_201 > _197)
            {
                _219 = (_137 - _197) / (_201 - _197);
            }
            else
            {
                _219 = 0.0;
            }
            float _215 = _219;
            return mix(_161.stopColors[_193], _161.stopColors[_193 + 1], vec4(_215));
        }
    }
    return _161.stopColors[(_40 + _41) - 1];
}

vec4 _46(vec2 _45)
{
    float _259;
    if (_161.gradientType == 2)
    {
        vec2 _261 = _45;
        mat3 _263 = _161.paintTransform;
        _259 = _25(_261, _263);
    }
    else
    {
        if (_161.gradientType == 3)
        {
            vec2 _275 = _45;
            mat3 _277 = _161.paintTransform;
            _259 = _29(_275, _277);
        }
        else
        {
            if (_161.gradientType == 4)
            {
                vec2 _287 = _45;
                mat3 _289 = _161.paintTransform;
                _259 = _33(_287, _289);
            }
            else
            {
                float _297;
                if (_161.useGradientTransform == 1)
                {
                    vec2 _300 = _45;
                    mat3 _302 = _161.paintTransform;
                    _297 = _21(_300, _302);
                }
                else
                {
                    vec2 _308 = _45;
                    float _310 = _161.gradientAngle;
                    _297 = _13(_308, _310);
                }
                _259 = _297;
            }
        }
    }
    float _315 = _259;
    int _317 = 0;
    int _318 = _161.stopCount;
    return _42(_315, _317, _318);
}

void main()
{
    vec2 _324 = (fragCoord * 2.0) - vec2(1.0);
    float _332 = dot(_324, _324);
    if (_332 > 1.0)
    {
        discard;
    }
    vec4 _342 = vertexColor;
    if (_161.gradientFill == 1)
    {
        vec2 _357 = clamp(texCoord, vec2(0.0), vec2(1.0));
        vec4 _351 = _46(_357);
        _342 = vec4(_351.xyz, _351.w * vertexColor.w);
    }
    float _372 = exp((-_332) * 3.5);
    float _378 = _372 * _342.w;
    if (_378 < 0.0030000000260770320892333984375)
    {
        discard;
    }
    fragColor = vec4(_342.xyz, _378);
}

