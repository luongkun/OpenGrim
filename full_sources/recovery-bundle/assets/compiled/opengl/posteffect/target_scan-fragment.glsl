#version 330

layout(std140) uniform FragmentCustomUniforms
{
    mat4 inverseViewProjection;
    vec3 targetCenter;
    float bandHeight;
    vec2 bandDirection;
    float waveAmount;
    float time;
    vec4 bandColor;
    float refractionStrength;
    float frostAmount;
    int passMode;
} _44;

uniform sampler2D maskTexture;
uniform sampler2D depthTexture;
uniform sampler2D sceneTexture;
uniform sampler2D frostTexture;

in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

vec3 _11(float _10)
{
    vec4 _26 = vec4((texCoord * 2.0) - vec2(1.0), _10, 1.0);
    vec4 _39 = _44.inverseViewProjection * _26;
    return _39.xyz / vec3(_39.w);
}

float _17(inout vec2 _16)
{
    float _61 = 0.0;
    float _63 = 4.0;
    float _65 = 1.60000002384185791015625;
    float _67 = 1.0;
    float _68 = 0.0;
    float _69 = 0.0;
    for (int _71 = 0; _71 < 5; _71++)
    {
        vec2 _81 = vec2(sin(_61), cos(_61));
        float _87 = (dot(_81, _16) * _63) + (_44.time * _65);
        float _99 = exp(sin(_87) - 1.0);
        _16 -= ((((_81 * _99) * cos(_87)) * _67) * 0.119999997317790985107421875);
        _68 += (_99 * _67);
        _69 += _67;
        _61 += 12.0;
        _67 *= 0.75;
        _63 *= 1.25;
        _65 *= 1.10000002384185791015625;
    }
    return _68 / max(_69, 9.9999997473787516355514526367188e-06);
}

float _22(vec3 _21)
{
    vec2 _146 = _21.xz - _44.targetCenter.xz;
    float _154 = length(_146);
    vec2 _160;
    if (_154 > 9.9999997473787516355514526367188e-06)
    {
        _160 = _146 / vec2(_154);
    }
    else
    {
        _160 = vec2(0.0);
    }
    vec2 _157 = _160;
    vec2 _174 = _157 * 2.599999904632568359375;
    float _175 = _17(_174);
    float _170 = (_175 - 0.13533528149127960205078125) / 0.864664733409881591796875;
    return (_170 - 0.5) * _44.waveAmount;
}

void main()
{
    float _189 = texture(maskTexture, texCoord).w;
    float _198 = texture(depthTexture, texCoord).x;
    if (_189 < 0.00999999977648258209228515625)
    {
        discard;
    }
    float _212 = _198;
    vec3 _211 = _11(_212);
    vec3 _222 = _211;
    float _215 = _211.y - (_44.bandHeight + _22(_222));
    float _227 = abs(_215);
    if (_44.passMode == 1)
    {
        float _237 = exp((-_227) / 0.25);
        if (_237 < 0.0030000000260770320892333984375)
        {
            discard;
        }
        vec2 _249 = vec2(dFdx(_215), dFdy(_215));
        float _255 = length(_249);
        vec2 _262;
        if (_255 > 9.999999717180685365747194737196e-10)
        {
            _262 = _249 / vec2(_255);
        }
        else
        {
            _262 = vec2(0.0);
        }
        vec2 _258 = _262;
        vec2 _271 = (_258 * _44.refractionStrength) * _237;
        vec2 _279 = clamp(texCoord + _271, vec2(0.0), vec2(1.0));
        vec3 _286 = texture(sceneTexture, _279).xyz;
        if (_44.frostAmount > 0.0)
        {
            _286 = mix(_286, texture(frostTexture, _279).xyz, vec3(min(_44.frostAmount, 1.0)));
        }
        fragColor = vec4(_286, _237 * _189);
        return;
    }
    float _320 = 1.0 - smoothstep(0.01400000043213367462158203125, 0.0199999995529651641845703125, _227);
    float _326 = 1.0 - smoothstep(0.004999999888241291046142578125, 0.0089999996125698089599609375, _227);
    float _332 = exp((-_227) / 0.119999997317790985107421875) * 0.550000011920928955078125;
    float _339 = exp((-_227) / 0.550000011920928955078125) * 0.14000000059604644775390625;
    float _346 = ((-_215) * _44.bandDirection.x) - 0.0199999995529651641845703125;
    float _354 = 0.0;
    if (_346 > 0.0)
    {
        float _359 = 0.5 * (0.25 + (0.75 * _44.bandDirection.y));
        _354 = (1.0 - clamp(_346 / _359, 0.0, 1.0)) * 0.5;
    }
    float _371 = ((_320 + _332) + _339) + _354;
    vec3 _379 = (_44.bandColor.xyz * _371) + (mix(_44.bandColor.xyz, vec3(1.0), vec3(0.699999988079071044921875)) * _326);
    float _397 = (clamp(_371 + _326, 0.0, 1.0) * _189) * _44.bandColor.w;
    if (_397 < 0.0030000000260770320892333984375)
    {
        discard;
    }
    fragColor = vec4(_379, _397);
}

