#version 330

layout(std140) uniform FragmentCustomUniforms
{
    mat4 sceneProjection;
    float refractionStrength;
    float refractionRadius;
    float refractionCurve;
    float dispersionStrength;
    float radialSplay;
    float frostAmount;
} _119;

uniform sampler2D sceneTexture;
uniform sampler2D frostTexture;

flat in vec3 lensCenterView;
flat in vec3 planeAxisX;
flat in vec4 lensParams;
flat in vec3 planeAxisZ;
flat in vec3 viewToLens0;
flat in vec3 viewToLens1;
flat in vec3 viewToLens2;
in vec2 localCoord;
in vec4 lensTint;
layout(location = 0) out vec4 fragColor;
in vec3 viewPoint;
flat in vec2 lensRing;

float _59(vec2 _58)
{
    float _446;
    if (int(lensParams.z) == 1)
    {
        _446 = abs(_58.x) + abs(_58.y);
    }
    else
    {
        _446 = length(_58);
    }
    return _446;
}

float _74(float _72, float _73)
{
    float _594 = max(fwidth(_72), 9.9999997473787516355514526367188e-06);
    return 1.0 - smoothstep(1.0 - min(_594, _73), 1.0, _72);
}

vec3 _11(vec3 _10)
{
    float _76 = dot(_10, _10);
    vec3 _87;
    if ((_76 > 1.0000000133514319600180897396058e-10) && (_76 < 1000000015047466219876688855040.0))
    {
        _87 = _10 * inversesqrt(_76);
    }
    else
    {
        _87 = vec3(0.0);
    }
    return _87;
}

vec3 _63(vec2 _62)
{
    if (int(lensParams.z) == 1)
    {
        return normalize(vec3(sign(_62.x), 1.0, sign(_62.y)));
    }
    float _477 = min(dot(_62, _62), 1.0);
    return vec3(_62.x, sqrt(1.0 - _477), _62.y);
}

float _18(float _15, float _16, float _17)
{
    return clamp((_17 - _15) / max(9.9999997473787516355514526367188e-06, _16 - _15), 0.0, 1.0);
}

vec3 _49(vec3 _46, vec3 _47, float _48)
{
    vec3 _305 = mix(_46, _47, vec3(_119.radialSplay));
    vec3 _297 = _11(_305);
    float _312 = -_119.refractionRadius;
    float _313 = 0.0;
    float _314 = _48;
    float _307 = _18(_312, _313, _314);
    float _317 = smoothstep(0.0, 1.0, _307);
    float _320 = pow(_317, _119.refractionCurve) * _119.refractionRadius;
    float _329 = 0.999000012874603271484375 * _119.refractionRadius;
    float _334 = clamp(_320 * _119.refractionStrength, -_329, _329);
    return ((-_297) * _334) * lensParams.x;
}

vec3 _28(vec3 _26, vec3 _27)
{
    float _143 = (_119.sceneProjection * vec4(_26, 1.0)).w;
    float _153 = (_119.sceneProjection * vec4(_26 + _27, 1.0)).w - _143;
    bool _170 = (_143 + _153) >= 0.0500000007450580596923828125;
    bool _178;
    if (!_170)
    {
        _178 = abs(_153) < 9.9999999747524270787835121154785e-07;
    }
    else
    {
        _178 = _170;
    }
    if (_178)
    {
        return _27;
    }
    return _27 * clamp((0.0500000007450580596923828125 - _143) / _153, 0.0, 1.0);
}

vec2 _23(vec3 _22)
{
    vec4 _115 = _119.sceneProjection * vec4(_22, 1.0);
    return _115.xy / vec2(max(_115.w, 0.0500000007450580596923828125));
}

vec2 _43(vec2 _42)
{
    vec3 _254 = lensCenterView;
    vec2 _251 = _23(_254);
    vec3 _269 = lensCenterView + (planeAxisX * lensParams.x);
    float _257 = length(_23(_269) - _251);
    float _274 = length(_42);
    vec2 _284;
    if ((_274 > _257) && (_274 > 9.999999717180685365747194737196e-10))
    {
        _284 = _42 * (_257 / _274);
    }
    else
    {
        _284 = _42;
    }
    return _284;
}

bool _34(vec2 _33)
{
    bool _196 = all(greaterThanEqual(_33, vec2(0.0)));
    bool _203;
    if (_196)
    {
        _203 = all(lessThanEqual(_33, vec2(1.0)));
    }
    else
    {
        _203 = _196;
    }
    return _203;
}

vec3 _39(inout vec2 _37, vec2 _38)
{
    vec2 _206 = _37;
    if (!_34(_206))
    {
        _37 = _38;
    }
    vec2 _213 = clamp(_37, vec2(0.0), vec2(1.0));
    vec3 _218 = texture(sceneTexture, _213).xyz;
    vec3 _232;
    if (_119.frostAmount <= 0.0)
    {
        _232 = _218;
    }
    else
    {
        _232 = mix(_218, texture(frostTexture, _213).xyz, vec3(min(_119.frostAmount, 1.0)));
    }
    return _232;
}

vec3 _55(vec2 _52, vec2 _53, vec2 _54)
{
    vec3 _353 = vec3(0.0);
    float _354 = 0.0;
    float _355 = 0.14285714924335479736328125;
    vec2 _357 = _53 * _119.dispersionStrength;
    for (int _364 = 1; _364 < 7; _364++)
    {
        float _373 = (float(_364) * _355) - 0.5;
        float _380 = 1.0 - abs(_373 * 2.0);
        vec2 _393 = _52 + (_357 * (_373 + 0.5));
        vec2 _394 = _54;
        vec3 _396 = _39(_393, _394);
        float _386 = _396.x;
        vec2 _404 = _52 + (_357 * _373);
        vec2 _405 = _54;
        vec3 _407 = _39(_404, _405);
        float _398 = _407.y;
        vec2 _417 = _52 + (_357 * (_373 - 0.5));
        vec2 _418 = _54;
        vec3 _420 = _39(_417, _418);
        float _410 = _420.z;
        _353 += (vec3(_386, _398, _410) * _380);
        _354 += _380;
    }
    return _353 / vec3(_354);
}

vec3 _69(vec2 _66, vec3 _67, float _68)
{
    vec3 _503 = (planeAxisX * _66.x) + (planeAxisZ * _66.y);
    vec3 _492 = _11(_503);
    mat3 _507 = mat3(vec3(viewToLens0), vec3(viewToLens1), vec3(viewToLens2));
    vec2 _530 = _66;
    vec3 _534 = transpose(_507) * _63(_530);
    vec3 _527 = _11(_534);
    vec2 _537 = _66;
    vec3 _541 = _527;
    vec3 _543 = _492;
    float _545 = _59(_537) - 1.0;
    vec3 _549 = _67;
    vec3 _551 = _49(_541, _543, _545) * _68;
    vec3 _536 = _28(_549, _551);
    vec3 _554 = _67;
    vec2 _553 = _23(_554);
    vec3 _561 = _67 + _536;
    vec2 _565 = _23(_561) - _553;
    vec2 _557 = _43(_565);
    vec2 _567 = _553 + _557;
    vec3 _575;
    if (_119.dispersionStrength < 0.001000000047497451305389404296875)
    {
        vec2 _578 = _567;
        vec2 _580 = _553;
        vec3 _582 = _39(_578, _580);
        _575 = _582;
    }
    else
    {
        vec2 _584 = _567;
        vec2 _586 = _557;
        vec2 _588 = _553;
        _575 = _55(_584, _586, _588);
    }
    return _575;
}

void main()
{
    vec2 _610 = localCoord;
    float _607 = _59(_610);
    float _615 = _607;
    float _617 = 0.100000001490116119384765625;
    float _613 = _74(_615, _617);
    float _623;
    if (lensParams.y <= 0.0)
    {
        _623 = 1.0;
    }
    else
    {
        _623 = smoothstep(1.0, max(1.0 - lensParams.y, 0.0), _607);
    }
    float _619 = _623;
    float _634 = (lensTint.w * _613) * _619;
    if (_634 < 0.0030000000260770320892333984375)
    {
        discard;
    }
    vec2 _651 = localCoord;
    vec3 _653 = viewPoint;
    float _655 = _619;
    fragColor = vec4(_69(_651, _653, _655) * lensTint.xyz, _634);
}

