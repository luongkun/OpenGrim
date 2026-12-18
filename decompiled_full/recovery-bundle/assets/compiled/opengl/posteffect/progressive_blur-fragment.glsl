#version 330

layout(std140) uniform FragmentCustomUniforms
{
    vec2 textureTexelSize;
    vec2 passDirection;
} _84;

uniform sampler2D radiusTexture;
uniform sampler2D sourceTexture;

in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

void main()
{
    float _8 = texture(radiusTexture, texCoord).x;
    if (_8 < 0.5)
    {
        fragColor = texture(sourceTexture, texCoord);
        return;
    }
    float _36 = max(_8 * 0.5, 0.25);
    vec4 _42 = texture(sourceTexture, texCoord);
    float _46 = 1.0;
    for (int _50 = 1; _50 <= 16; _50++)
    {
        float _60 = float(_50) / 16.0;
        float _65 = _60 * _8;
        float _69 = exp((((-0.5) * _65) * _65) / (_36 * _36));
        vec2 _81 = (_84.passDirection * _84.textureTexelSize) * _65;
        _42 += (texture(sourceTexture, texCoord + _81) * _69);
        _42 += (texture(sourceTexture, texCoord - _81) * _69);
        _46 += (_69 * 2.0);
    }
    fragColor = _42 / vec4(max(_46, 9.9999997473787516355514526367188e-06));
}

