#version 330

layout(std140) uniform FragmentCustomUniforms
{
    vec2 texelSize;
    vec2 offsetPixels;
    float spreadRadius;
} _32;

uniform sampler2D sourceTexture;

in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

float _11(vec2 _10)
{
    return texture(sourceTexture, _10).x;
}

void main()
{
    vec2 _26 = texCoord - (_32.offsetPixels * _32.texelSize);
    bool _45 = _32.spreadRadius >= 0.0;
    vec2 _54 = _26;
    float _53 = _11(_54);
    float _57 = abs(_32.spreadRadius);
    float _112;
    for (int _62 = 1; _62 <= 4; _62++)
    {
        float _71 = (_57 * float(_62)) / 4.0;
        for (int _78 = 0; _78 < 16; _78++)
        {
            float _87 = (6.283185482025146484375 * float(_78)) / 16.0;
            vec2 _94 = (vec2(cos(_87), sin(_87)) * _71) * _32.texelSize;
            vec2 _109 = _26 + _94;
            float _105 = _11(_109);
            if (_45)
            {
                _112 = max(_53, _105);
            }
            else
            {
                _112 = min(_53, _105);
            }
            _53 = _112;
        }
    }
    fragColor = vec4(_53);
}

