#version 330

layout(std140) uniform FragmentCustomUniforms
{
    float normalizedCornerRadius;
    vec2 normalizedHalfSize;
    float normalizedOriginalCornerRadius;
    vec2 normalizedOriginalHalfSize;
    vec2 normalizedOriginalCenterOffset;
    vec4 shadowColor;
    vec4 colorModulator;
    int shapeType;
    int showShadowBehindNode;
} _636;

in vec2 normalizedShadowCoordinate;
layout(location = 0) out vec4 fragColor;

float _42(float _41)
{
    return max(0.0, 1.0 - abs(_41));
}

float _39(float _38)
{
    if (_38 < (-1.0))
    {
        return 0.0;
    }
    if (_38 < 0.0)
    {
        return (0.5 * (_38 + 1.0)) * (_38 + 1.0);
    }
    if (_38 < 1.0)
    {
        return 0.5 - ((0.5 * _38) * (_38 - 2.0));
    }
    return 1.0;
}

float _70(vec2 _68, vec2 _69)
{
    float _509 = _68.y / max(_69.y, 9.9999997473787516355514526367188e-06);
    float _516 = _69.x * sqrt(max(0.0, 1.0 - (_509 * _509)));
    float _530 = _68.x + _516;
    float _536 = _68.x - _516;
    return _39(_530) - _39(_536);
}

float _74(vec2 _72, vec2 _73)
{
    float _541 = clamp(-1.0, _72.y - _73.y, _72.y + _73.y);
    float _553 = clamp(1.0, _72.y - _73.y, _72.y + _73.y);
    if (_541 == _553)
    {
        return 0.0;
    }
    float _571 = (_553 - _541) / 4.0;
    float _576 = _541 + (_571 * 0.5);
    float _581 = 0.0;
    float _582 = 0.0;
    for (int _583 = 0; _583 < 4; _583++)
    {
        float _592 = _576;
        float _591 = _42(_592);
        vec2 _602 = vec2(_72.x, _72.y - _576);
        vec2 _603 = _73;
        _581 += (_70(_602, _603) * _591);
        _582 += _591;
        _576 += _571;
    }
    float _619 = _553;
    float _622 = _541;
    float _618 = (_39(_619) - _39(_622)) / max(_582, 9.9999997473787516355514526367188e-06);
    return _581 * _618;
}

float _50(float _45, float _46, float _47, float _48, float _49)
{
    float _254 = min((_49 - _47) - abs(_46), 0.0);
    float _262 = (_48 - _47) + sqrt(max(0.0, (_47 * _47) - (_254 * _254)));
    float _279 = _45 + _262;
    float _284 = _45 - _262;
    return _39(_279) - _39(_284);
}

float _56(vec2 _53, float _54, vec2 _55)
{
    float _289 = _53.x;
    float _292 = _53.y;
    float _295 = _54;
    float _297 = _55.x;
    float _300 = _55.y;
    return _50(_289, _292, _295, _297, _300);
}

float _61(vec2 _58, float _59, vec2 _60)
{
    float _306 = _58.y;
    float _309 = _58.x;
    float _312 = _59;
    float _314 = _60.y;
    float _317 = _60.x;
    return _50(_306, _309, _312, _314, _317);
}

float _66(vec2 _63, vec2 _64, float _65)
{
    float _323 = 0.0;
    float _324 = 0.0;
    float _334;
    float _346;
    if (abs(_63.x) > abs(_63.y))
    {
        _334 = clamp(-1.0, _63.y - _64.y, _63.y + _64.y);
        _346 = clamp(1.0, _63.y - _64.y, _63.y + _64.y);
        if (_334 == _346)
        {
            return 0.0;
        }
        float _364 = (_346 - _334) / 4.0;
        float _370 = _334 + (_364 * 0.5);
        for (int _377 = 0; _377 < 4; _377++)
        {
            float _388 = _370;
            float _387 = _42(_388);
            vec2 _398 = vec2(_63.x, _63.y - _370);
            float _399 = _65;
            vec2 _401 = _64;
            _324 += (_56(_398, _399, _401) * _387);
            _323 += _387;
            _370 += _364;
        }
    }
    else
    {
        _334 = clamp(-1.0, _63.x - _64.x, _63.x + _64.x);
        _346 = clamp(1.0, _63.x - _64.x, _63.x + _64.x);
        if (_334 == _346)
        {
            return 0.0;
        }
        float _446 = (_346 - _334) / 4.0;
        float _451 = _334 + (_446 * 0.5);
        for (int _456 = 0; _456 < 4; _456++)
        {
            float _465 = _451;
            float _464 = _42(_465);
            vec2 _475 = vec2(_63.x - _451, _63.y);
            float _476 = _65;
            vec2 _478 = _64;
            _324 += (_61(_475, _476, _478) * _464);
            _323 += _464;
            _451 += _446;
        }
    }
    float _494 = _346;
    float _497 = _334;
    float _493 = (_39(_494) - _39(_497)) / max(_323, 9.9999997473787516355514526367188e-06);
    return _324 * _493;
}

float _36(vec2 _34, vec2 _35)
{
    vec2 _182 = max(_35, vec2(9.9999997473787516355514526367188e-06));
    float _186 = length(_34 / _182);
    float _191 = length(_34 / (_182 * _182));
    if (_191 <= 9.9999997473787516355514526367188e-06)
    {
        return -min(_182.x, _182.y);
    }
    return (_186 * (_186 - 1.0)) / _191;
}

float _26(vec2 _24, vec2 _25)
{
    vec2 _142 = abs(_24) - _25;
    return length(max(_142, vec2(0.0))) + min(max(_142.x, _142.y), 0.0);
}

float _32(vec2 _29, vec2 _30, float _31)
{
    float _162 = clamp(_31, 0.0, min(_30.x, _30.y));
    vec2 _174 = _29;
    vec2 _176 = _30 - vec2(_162);
    return _26(_174, _176) - _162;
}

float _10(float _9)
{
    float _76 = max(fwidth(_9), 9.9999997473787516355514526367188e-06);
    return 1.0 - smoothstep((-0.5) * _76, 0.5 * _76, _9);
}

float _13()
{
    return fract(sin(dot(vec2(12.98980045318603515625, 78.233001708984375), gl_FragCoord.xy)) * 43758.546875);
}

vec4 _19(vec4 _18)
{
    float _107 = (_13() - 0.5) * 0.007842999882996082305908203125;
    vec4 _119;
    if (_18.w > 0.0)
    {
        _119 = vec4(clamp(_18.xyz + vec3(_107), vec3(0.0), vec3(1.0)), _18.w);
    }
    else
    {
        _119 = _18;
    }
    return _119;
}

void main()
{
    float _652;
    if (_636.shapeType == 3)
    {
        vec2 _645 = max(_636.normalizedHalfSize - vec2(1.0), vec2(9.9999997473787516355514526367188e-06));
        float _660;
        if (length(normalizedShadowCoordinate / _645) < 1.0)
        {
            _660 = 1.0;
        }
        else
        {
            vec2 _664 = normalizedShadowCoordinate;
            vec2 _666 = _636.normalizedHalfSize;
            _660 = _74(_664, _666);
        }
        _652 = _660;
    }
    else
    {
        vec2 _672 = _636.normalizedHalfSize - vec2(_636.normalizedCornerRadius + 1.0);
        float _687;
        if (all(lessThan(abs(normalizedShadowCoordinate), _672)))
        {
            _687 = 1.0;
        }
        else
        {
            vec2 _691 = normalizedShadowCoordinate;
            vec2 _693 = _636.normalizedHalfSize;
            float _696 = _636.normalizedCornerRadius;
            _687 = _66(_691, _693, _696);
        }
        _652 = _687;
    }
    vec2 _701 = normalizedShadowCoordinate + _636.normalizedOriginalCenterOffset;
    float _710;
    if (_636.shapeType == 3)
    {
        vec2 _713 = _701;
        vec2 _715 = _636.normalizedOriginalHalfSize;
        _710 = _36(_713, _715);
    }
    else
    {
        vec2 _721 = _701;
        vec2 _723 = _636.normalizedOriginalHalfSize;
        float _726 = _636.normalizedOriginalCornerRadius;
        _710 = _32(_721, _723, _726);
    }
    float _706 = _710;
    if (_636.showShadowBehindNode == 0)
    {
        float _737 = _706;
        _652 *= (1.0 - _10(_737));
    }
    vec4 _743 = _636.shadowColor * _636.colorModulator;
    _743.w *= _652;
    vec4 _759 = _743;
    fragColor = _19(_759);
}

