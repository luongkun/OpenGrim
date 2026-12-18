#version 330

layout(std140) uniform FragmentCustomUniforms
{
    vec4 fogParams;
    float blurStrength;
    float skipSky;
    float zeroToOneDepth;
} _17;

uniform sampler2D depthTexture;
uniform sampler2D blurredTexture;

in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

float _12(float _9, float _10, float _11)
{
    if (_17.zeroToOneDepth > 0.5)
    {
        return (_10 * _11) / (_11 - (_9 * (_11 - _10)));
    }
    float _40 = (_9 * 2.0) - 1.0;
    return ((2.0 * _10) * _11) / ((_11 + _10) - (_40 * (_11 - _10)));
}

void main()
{
    float _62 = texture(depthTexture, texCoord).x;
    float _76 = (_17.fogParams.w > _17.fogParams.z) ? 0.0 : 1.0;
    bool _90 = _17.skipSky > 0.5;
    bool _99;
    if (_90)
    {
        _99 = abs(_62 - _76) <= 9.9999997473787516355514526367188e-06;
    }
    else
    {
        _99 = _90;
    }
    if (_99)
    {
        discard;
    }
    float _104 = _62;
    float _106 = _17.fogParams.w;
    float _109 = _17.fogParams.z;
    float _103 = _12(_104, _106, _109);
    float _113 = max(mix(_17.fogParams.x, _17.fogParams.y, 0.4000000059604644775390625), _17.fogParams.x + 12.0);
    _113 = min(_113, _17.fogParams.y - 1.0);
    float _131 = clamp(smoothstep(_113, _17.fogParams.y, _103) * _17.blurStrength, 0.0, 1.0);
    vec4 _143 = texture(blurredTexture, texCoord);
    fragColor = vec4(_143.xyz, _131);
}

