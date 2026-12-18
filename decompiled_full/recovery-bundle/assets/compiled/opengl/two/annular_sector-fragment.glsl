#version 330

layout(std140) uniform FragmentCustomUniforms
{
    vec2 size;
    float innerRadius;
    float outerRadius;
    float startAngle;
    float sweepAngle;
    float smoothness;
    int textured;
    int roundCaps;
    int screenTexture;
    vec2 screenSize;
    vec4 colorModulator;
    int gradientFill;
    vec4 topLeft;
    vec4 bottomLeft;
    vec4 topRight;
    vec4 bottomRight;
    int gradientType;
    int stopCount;
    vec4 stopColors[64];
    float stopOffsets[64];
    float gradientAngle;
    mat3 paintTransform;
    int gradientColorSpace;
    int useGradientTransform;
} _635;

uniform sampler2D inTexture;

in vec2 fragCoord;
in vec4 vertexColor;
in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

float _57(float _56)
{
    float _300 = mod(_56, 6.283185482025146484375);
    float _305;
    if (_300 < 0.0)
    {
        _305 = _300 + 6.283185482025146484375;
    }
    else
    {
        _305 = _300;
    }
    return _305;
}

float _68(vec2 _62, float _63, float _64, float _65, float _66, bool _67)
{
    bool _315 = abs(_66) >= 6.283085346221923828125;
    float _320 = mod(_66, 6.283185482025146484375);
    if (_320 < 0.0)
    {
        _320 += 6.283185482025146484375;
    }
    if (_315)
    {
        _320 = 6.283185482025146484375;
    }
    float _332 = length(_62);
    if (_315)
    {
        return max(_63 - _332, _332 - _64);
    }
    float _352 = atan(_62.y, _62.x);
    float _354 = _65;
    float _346 = mod((_57(_352) - _57(_354)) + 6.283185482025146484375, 6.283185482025146484375);
    if (!_67)
    {
        float _364 = max(_63 - _332, _332 - _64);
        float _376;
        if (_346 <= _320)
        {
            _376 = (-min(_346, _320 - _346)) * _332;
        }
        else
        {
            _376 = min(_346 - _320, 6.283185482025146484375 - _346) * _332;
        }
        float _372 = _376;
        return max(_364, _372);
    }
    float _401 = (_63 + _64) * 0.5;
    float _406 = max((_64 - _63) * 0.5, 0.0);
    if (_406 <= 0.001000000047497451305389404296875)
    {
        float _417 = max(_63 - _332, _332 - _64);
        float _429;
        if (_346 <= _320)
        {
            _429 = (-min(_346, _320 - _346)) * _332;
        }
        else
        {
            _429 = min(_346 - _320, 6.283185482025146484375 - _346) * _332;
        }
        float _425 = _429;
        return max(_417, _425);
    }
    float _459;
    if (_346 <= _320)
    {
        _459 = _65 + _346;
    }
    else
    {
        float _464 = _346 - _320;
        float _468 = 6.283185482025146484375 - _346;
        float _474;
        if (_468 < _464)
        {
            _474 = _65;
        }
        else
        {
            _474 = _65 + _320;
        }
        _459 = _474;
    }
    vec2 _483 = vec2(cos(_459), sin(_459)) * _401;
    return length(_62 - _483) - _406;
}

float _76(vec2 _71, vec2 _72, vec4 _73, float _74, bool _75)
{
    float _499 = max(_74, 0.001000000047497451305389404296875);
    float _502 = max(0.0, min(_72.x, _72.y) - _499);
    float _511 = clamp(max(_73.x, _73.y), 0.0, _502);
    float _519 = max(max(_73.x, _73.y) - _511, 0.0);
    float _528 = clamp(min(_73.x, _73.y) - _519, 0.0, _511);
    vec2 _538 = _71;
    float _540 = _528;
    float _542 = _511;
    float _544 = _73.z;
    float _548 = _73.w;
    bool _551 = _75;
    return _68(_538, _540, _542, _544, _548, _551);
}

vec3 _47(vec3 _46)
{
    vec3 _237 = _46 / vec3(12.9200000762939453125);
    vec3 _242 = pow((_46 + vec3(0.054999999701976776123046875)) / vec3(1.05499994754791259765625), vec3(2.400000095367431640625));
    bvec3 _259 = lessThanEqual(_46, vec3(0.040449999272823333740234375));
    return vec3(_259.x ? _237.x : _242.x, _259.y ? _237.y : _242.y, _259.z ? _237.z : _242.z);
}

vec3 _53(vec3 _52)
{
    return mat3(vec3(1.224745273590087890625, -0.042057968676090240478515625, -0.01964226923882961273193359375), vec3(-0.22490437328815460205078125, 1.04208099842071533203125, -0.07865490019321441650390625), vec3(0.0, 0.0, 1.0985372066497802734375)) * _52;
}

vec3 _50(vec3 _49)
{
    vec3 _263 = _49 * 12.9200000762939453125;
    vec3 _266 = (pow(max(_49, vec3(0.0)), vec3(0.4166666567325592041015625)) * 1.05499994754791259765625) - vec3(0.054999999701976776123046875);
    bvec3 _281 = lessThanEqual(_49, vec3(0.003130800090730190277099609375));
    return vec3(_281.x ? _263.x : _266.x, _281.y ? _263.y : _266.y, _281.z ? _263.z : _266.z);
}

float _8()
{
    return fract(sin(dot(vec2(12.98980045318603515625, 78.233001708984375), gl_FragCoord.xy)) * 43758.546875);
}

vec4 _14(vec4 _13)
{
    float _116 = (_8() - 0.5) * 0.007842999882996082305908203125;
    vec4 _128;
    if (_13.w > 0.0)
    {
        _128 = vec4(clamp(_13.xyz + vec3(_116), vec3(0.0), vec3(1.0)), _13.w);
    }
    else
    {
        _128 = _13;
    }
    return _128;
}

float _34(vec2 _32, mat3 _33)
{
    vec2 _190 = (_33 * vec3(_32, 1.0)).xy;
    return length(_190);
}

float _38(vec2 _36, mat3 _37)
{
    vec2 _202 = (_37 * vec3(_36, 1.0)).xy;
    return fract((atan(_202.y, _202.x) / 6.283185482025146484375) + 1.0);
}

float _42(vec2 _40, mat3 _41)
{
    vec2 _221 = abs((_41 * vec3(_40, 1.0)).xy);
    return _221.x + _221.y;
}

float _30(vec2 _28, mat3 _29)
{
    return (_29 * vec3(_28, 1.0)).x;
}

float _22(vec2 _20, float _21)
{
    vec2 _151 = _20 - vec2(0.5);
    vec2 _155 = vec2(cos(_21), sin(_21));
    float _161 = max(abs(_155.x) + abs(_155.y), 9.9999997473787516355514526367188e-06);
    return (dot(_151, _155) / _161) + 0.5;
}

vec4 _96(float _93, int _94, int _95)
{
    float _613 = clamp(_93, 0.0, 1.0);
    if (_95 <= 0)
    {
        return vec4(1.0);
    }
    bool _625 = _95 == 1;
    bool _642;
    if (!_625)
    {
        _642 = _613 <= _635.stopOffsets[_94];
    }
    else
    {
        _642 = _625;
    }
    if (_642)
    {
        return _635.stopColors[_94];
    }
    float _693;
    for (int _651 = 0; _651 < 63; _651++)
    {
        if (_651 >= (_95 - 1))
        {
            break;
        }
        int _667 = _94 + _651;
        float _671 = _635.stopOffsets[_667];
        float _675 = _635.stopOffsets[_667 + 1];
        if ((_613 >= _671) && (_613 <= _675))
        {
            if (_675 > _671)
            {
                _693 = (_613 - _671) / (_675 - _671);
            }
            else
            {
                _693 = 0.0;
            }
            float _689 = _693;
            return mix(_635.stopColors[_667], _635.stopColors[_667 + 1], vec4(_689));
        }
    }
    return _635.stopColors[(_94 + _95) - 1];
}

vec4 _100(vec2 _99)
{
    if (_635.gradientType == 0)
    {
        vec2 _733 = clamp(_99, vec2(0.0), vec2(1.0));
        vec4 _738 = mix(_635.topLeft, _635.topRight, vec4(_733.x));
        vec4 _749 = mix(_635.bottomLeft, _635.bottomRight, vec4(_733.x));
        vec4 _760 = mix(_738, _749, vec4(_733.y));
        if (_635.gradientColorSpace == 1)
        {
            vec3 _773 = _760.xyz;
            vec3 _777 = _47(_773);
            vec3 _779 = _53(_777);
            vec3 _780 = _50(_779);
            _760.x = _780.x;
            _760.y = _780.y;
            _760.z = _780.z;
        }
        vec4 _787 = _760;
        return _14(_787);
    }
    float _797;
    if (_635.gradientType == 2)
    {
        vec2 _799 = _99;
        mat3 _801 = _635.paintTransform;
        _797 = _34(_799, _801);
    }
    else
    {
        if (_635.gradientType == 3)
        {
            vec2 _813 = _99;
            mat3 _815 = _635.paintTransform;
            _797 = _38(_813, _815);
        }
        else
        {
            if (_635.gradientType == 4)
            {
                vec2 _826 = _99;
                mat3 _828 = _635.paintTransform;
                _797 = _42(_826, _828);
            }
            else
            {
                float _837;
                if (_635.useGradientTransform == 1)
                {
                    vec2 _840 = _99;
                    mat3 _842 = _635.paintTransform;
                    _837 = _30(_840, _842);
                }
                else
                {
                    vec2 _848 = _99;
                    float _850 = _635.gradientAngle;
                    _837 = _22(_848, _850);
                }
                _797 = _837;
            }
        }
    }
    float _857 = _797;
    int _859 = 0;
    int _860 = _635.stopCount;
    vec4 _855 = _96(_857, _859, _860);
    if (_635.gradientColorSpace == 1)
    {
        vec3 _869 = _855.xyz;
        vec3 _873 = _47(_869);
        vec3 _875 = _53(_873);
        vec3 _876 = _50(_875);
        _855.x = _876.x;
        _855.y = _876.y;
        _855.z = _876.z;
    }
    vec4 _883 = _855;
    return _14(_883);
}

vec3 _81(vec2 _79, vec2 _80)
{
    float _556 = max(_80.y / 3.0, 9.9999997473787516355514526367188e-06);
    vec2 _562 = floor((_79 * _80) / vec2(_556));
    float _570 = mod(_562.x + _562.y, 2.0);
    return mix(vec3(1.0), vec3(0.88235294818878173828125), vec3(_570));
}

vec4 _88(vec2 _84, vec2 _85, vec4 _86, vec4 _87)
{
    vec2 _587 = _84;
    vec2 _589 = _85;
    vec3 _586 = _81(_587, _589);
    vec3 _592 = mix(_586, _86.xyz, vec3(clamp(_86.w, 0.0, 1.0)));
    return vec4(_592 * _87.xyz, _87.w);
}

void main()
{
    float _888 = max(_635.smoothness, 0.001000000047497451305389404296875);
    vec2 _893 = _635.size * 0.5;
    vec2 _898 = (fragCoord * _635.size) - _893;
    vec2 _921 = _898;
    vec2 _923 = _893;
    vec4 _925 = vec4(_635.innerRadius, _635.outerRadius, _635.startAngle, _635.sweepAngle);
    float _926 = _635.smoothness;
    bool _929 = _635.roundCaps == 1;
    float _907 = _76(_921, _923, _925, _926, _929);
    float _931 = 1.0 - smoothstep(-_888, _888, _907);
    vec4 _943;
    if (_635.gradientFill > 0)
    {
        vec2 _946 = fragCoord;
        _943 = _100(_946);
    }
    else
    {
        _943 = vertexColor;
    }
    vec4 _938 = _943;
    if (_635.gradientFill == 1)
    {
        _938.w *= vertexColor.w;
    }
    else
    {
        if (_635.gradientFill == 2)
        {
            vec2 _971 = fragCoord;
            vec2 _973 = _635.size;
            vec4 _976 = _938;
            vec4 _978 = vertexColor;
            _938 = _88(_971, _973, _976, _978);
        }
    }
    if (_635.textured == 1)
    {
        vec2 _987 = texCoord;
        bool _993 = _635.screenTexture == 1;
        bool _1000;
        if (_993)
        {
            _1000 = _635.screenSize.x > 0.0;
        }
        else
        {
            _1000 = _993;
        }
        bool _1006;
        if (_1000)
        {
            _1006 = _635.screenSize.y > 0.0;
        }
        else
        {
            _1006 = _1000;
        }
        if (_1006)
        {
            _987 = gl_FragCoord.xy / _635.screenSize;
        }
        _938 *= texture(inTexture, _987);
    }
    _938.w *= _931;
    if (_938.w < 0.001000000047497451305389404296875)
    {
        discard;
    }
    fragColor = _938 * _635.colorModulator;
}

