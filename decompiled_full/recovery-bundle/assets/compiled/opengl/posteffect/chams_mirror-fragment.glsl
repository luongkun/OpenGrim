#version 330

layout(std140) uniform FragmentCustomUniforms
{
    float mirrorOpacity;
    int mirrorFlip;
    vec4 tintColor;
} _35;

uniform sampler2D maskTexture;
uniform sampler2D backgroundTexture;

in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

void main()
{
    float _8 = texture(maskTexture, texCoord).w;
    if (_8 < 0.00999999977648258209228515625)
    {
        discard;
    }
    float _30 = _8 * _35.tintColor.w;
    if (_30 < 0.0030000000260770320892333984375)
    {
        discard;
    }
    vec2 _54;
    if (_35.mirrorFlip == 1)
    {
        _54 = vec2(1.0 - texCoord.x, texCoord.y);
    }
    else
    {
        _54 = texCoord;
    }
    vec2 _48 = _54;
    vec3 _72 = texture(backgroundTexture, texCoord).xyz;
    vec3 _78 = texture(backgroundTexture, _48).xyz;
    fragColor = vec4(mix(_72, _78, vec3(clamp(_35.mirrorOpacity, 0.0, 1.0))) * _35.tintColor.xyz, _30);
}

