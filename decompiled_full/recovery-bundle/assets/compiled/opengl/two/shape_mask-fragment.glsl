#version 330

layout(std140) uniform FragmentCustomUniforms
{
    vec2 shapeSize;
    vec2 quadSize;
    vec2 mergeOffset;
    vec2 mergeHalfSize;
    vec4 mergeRadii;
    float mergeBlend;
    vec4 cornerRadii;
    vec4 cornerSmoothing;
    float smoothness;
    float innerSmoothness;
    float strokeThickness;
    int shapeType;
    int strokeMask;
} _611;

in vec2 fragCoord;
layout(location = 0) out vec4 fragColor;

float _41(vec2 _39, vec2 _40)
{
    vec2 _303 = max(_40, vec2(9.9999997473787516355514526367188e-06));
    float _307 = length(_39 / _303);
    float _312 = length(_39 / (_303 * _303));
    if (_312 <= 9.9999997473787516355514526367188e-06)
    {
        return -min(_303.x, _303.y);
    }
    return (_307 * (_307 - 1.0)) / _312;
}

float _19(vec2 _17, vec4 _18)
{
    float _130;
    if (_17.x > 0.0)
    {
        float _137;
        if (_17.y > 0.0)
        {
            _137 = _18.x;
        }
        else
        {
            _137 = _18.y;
        }
        _130 = _137;
    }
    else
    {
        float _150;
        if (_17.y > 0.0)
        {
            _150 = _18.z;
        }
        else
        {
            _150 = _18.w;
        }
        _130 = _150;
    }
    return _130;
}

float _23(vec2 _21, vec4 _22)
{
    float _167;
    if (_21.x > 0.0)
    {
        float _173;
        if (_21.y > 0.0)
        {
            _173 = _22.x;
        }
        else
        {
            _173 = _22.y;
        }
        _167 = _173;
    }
    else
    {
        float _186;
        if (_21.y > 0.0)
        {
            _186 = _22.z;
        }
        else
        {
            _186 = _22.w;
        }
        _167 = _186;
    }
    return _167;
}

float _36(vec2 _32, vec2 _33, vec4 _34, vec4 _35)
{
    if (all(equal(_34, vec4(0.0))))
    {
        vec2 _243 = abs(_32) - _33;
        return max(_243.x, _243.y);
    }
    vec2 _255 = _32;
    vec4 _257 = _34;
    float _254 = _19(_255, _257);
    vec2 _260 = (abs(_32) - _33) + vec2(_254);
    vec2 _268 = max(_260, vec2(0.0));
    vec2 _272 = _32;
    vec4 _274 = _35;
    float _271 = max(_23(_272, _274), 1.0);
    float _278 = pow(pow(_268.x, _271) + pow(_268.y, _271), 1.0 / _271);
    return (min(max(_260.x, _260.y), 0.0) + _278) - _254;
}

float _29(vec2 _26, vec2 _27, vec4 _28)
{
    vec4 _198 = clamp(_28, vec4(0.0), vec4(min(_27.x, _27.y)));
    vec2 _209 = _26;
    vec4 _211 = _198;
    float _208 = _19(_209, _211);
    vec2 _214 = (abs(_26) - _27) + vec2(_208);
    return (min(max(_214.x, _214.y), 0.0) + length(max(_214, vec2(0.0)))) - _208;
}

float _51(vec2 _46, vec2 _47, vec4 _48, vec4 _49, int _50)
{
    if (_50 == 3)
    {
        vec2 _343 = _46;
        vec2 _345 = _47;
        return _41(_343, _345);
    }
    if (all(equal(_48, vec4(0.0))))
    {
        vec2 _354 = abs(_46) - _47;
        return max(_354.x, _354.y);
    }
    if (_50 == 1)
    {
        vec2 _370 = _46;
        vec2 _372 = _47;
        vec4 _374 = _48;
        vec4 _376 = _49;
        return _36(_370, _372, _374, _376);
    }
    vec2 _380 = _46;
    vec2 _382 = _47;
    vec4 _384 = _48;
    return _29(_380, _382, _384);
}

float _57(float _54, float _55, float _56)
{
    float _389 = max(_56, 9.9999999747524270787835121154785e-07);
    float _393 = clamp(0.5 + ((0.5 * (_55 - _54)) / _389), 0.0, 1.0);
    return mix(_55, _54, _393) - ((_389 * _393) * (1.0 - _393));
}

float _67(float _64, float _65, float _66)
{
    float _424 = max(_66, 9.9999997473787516355514526367188e-06);
    return 1.0 - smoothstep(_65 - _424, _65, _64);
}

float _76(float _70, vec4 _71, int _72, float _73, float _74, float _75)
{
    if (all(equal(_71, vec4(0.0))))
    {
        float _441 = 1.0 - step(1.0, _70);
        if (_72 == 1)
        {
            float _449 = smoothstep((1.0 - _73) - _75, 1.0 - _73, _70);
            return _449 * _441;
        }
        return _441;
    }
    if (_72 == 1)
    {
        float _468 = smoothstep(((1.0 - _73) - _75) - _74, (1.0 - _73) - _74, _70);
        float _482 = _70;
        float _484 = 1.0;
        float _485 = _74;
        float _481 = _67(_482, _484, _485);
        return _468 * _481;
    }
    float _492 = _70;
    float _494 = 1.0;
    float _495 = _74;
    return _67(_492, _494, _495);
}

float _104(vec2 _91, vec2 _92, vec4 _93, vec4 _94, int _95, int _96, float _97, float _98, float _99, vec2 _100, vec2 _101, vec4 _102, float _103)
{
    vec2 _561 = _91;
    vec2 _563 = _92 - vec2(1.0);
    vec4 _564 = _93;
    vec4 _566 = _94;
    int _568 = _95;
    float _558 = _51(_561, _563, _564, _566, _568);
    vec2 _577 = _91 - _100;
    vec2 _578 = _101 - vec2(1.0);
    vec4 _579 = _102;
    vec4 _581 = _94;
    int _583 = _95;
    float _571 = _51(_577, _578, _579, _581, _583);
    float _586 = _558;
    float _588 = _571;
    float _590 = _103;
    float _593 = _57(_586, _588, _590);
    vec4 _594 = _93;
    int _596 = _96;
    float _598 = _97;
    float _600 = _98;
    float _602 = _99;
    return _76(_593, _594, _596, _598, _600, _602);
}

float _62(float _60, float _61)
{
    return max(_60, -(_60 + max(_61, 0.0)));
}

float _10(float _9)
{
    float _106 = max(fwidth(_9), 9.9999997473787516355514526367188e-06);
    return 1.0 - smoothstep((-0.5) * _106, 0.5 * _106, _9);
}

float _88(vec2 _79, vec2 _80, vec4 _81, vec4 _82, int _83, int _84, float _85, float _86, float _87)
{
    if (_83 == 3)
    {
        vec2 _505 = _79;
        vec2 _507 = _80;
        vec4 _509 = _81;
        vec4 _511 = _82;
        int _513 = _83;
        float _504 = _51(_505, _507, _509, _511, _513);
        if (_84 == 1)
        {
            float _520 = _504;
            float _522 = _85;
            _504 = _62(_520, _522);
        }
        float _525 = _504;
        return _10(_525);
    }
    vec2 _533 = _79;
    vec2 _535 = _80 - vec2(1.0);
    vec4 _536 = _81;
    vec4 _538 = _82;
    int _540 = _83;
    float _529 = _51(_533, _535, _536, _538, _540);
    float _543 = _529;
    vec4 _545 = _81;
    int _547 = _84;
    float _549 = _85;
    float _551 = _86;
    float _553 = _87;
    return _76(_543, _545, _547, _549, _551, _553);
}

void main()
{
    bool _615 = _611.mergeHalfSize.x > 0.0;
    bool _621;
    if (_615)
    {
        _621 = _611.mergeHalfSize.y > 0.0;
    }
    else
    {
        _621 = _615;
    }
    bool _608 = _621;
    vec2 _624;
    if (_608)
    {
        _624 = _611.quadSize;
    }
    else
    {
        _624 = _611.shapeSize;
    }
    vec2 _622 = _624;
    vec2 _635 = _611.shapeSize * 0.5;
    vec2 _639 = (_622 * 0.5) - (fragCoord * _622);
    float _650;
    if (_608)
    {
        vec2 _663 = _639;
        vec2 _665 = _635;
        vec4 _667 = _611.cornerRadii;
        vec4 _671 = _611.cornerSmoothing;
        int _674 = _611.shapeType;
        int _678 = _611.strokeMask;
        float _681 = _611.strokeThickness;
        float _684 = _611.smoothness;
        float _687 = _611.innerSmoothness;
        vec2 _690 = _611.mergeOffset;
        vec2 _693 = _611.mergeHalfSize;
        vec4 _696 = _611.mergeRadii;
        float _699 = _611.mergeBlend;
        _650 = _104(_663, _665, _667, _671, _674, _678, _681, _684, _687, _690, _693, _696, _699);
    }
    else
    {
        vec2 _704 = _639;
        vec2 _706 = _635;
        vec4 _708 = _611.cornerRadii;
        vec4 _711 = _611.cornerSmoothing;
        int _714 = _611.shapeType;
        int _717 = _611.strokeMask;
        float _720 = _611.strokeThickness;
        float _723 = _611.smoothness;
        float _726 = _611.innerSmoothness;
        _650 = _88(_704, _706, _708, _711, _714, _717, _720, _723, _726);
    }
    float _648 = _650;
    fragColor = vec4(1.0, 1.0, 1.0, _648);
}

