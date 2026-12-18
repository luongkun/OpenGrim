#version 330

layout(std140) uniform FragmentCustomUniforms
{
    vec2 texelSize;
    vec2 direction;
    float centerWeight;
    int tapCount;
    vec4 taps[64];
} _17;

uniform sampler2D inTexture;

in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

void main()
{
    vec2 _9 = _17.direction * _17.texelSize;
    vec4 _27 = texture(inTexture, texCoord) * _17.centerWeight;
    int _43 = _17.tapCount >> 1;
    for (int _49 = 0; _49 < _43; _49++)
    {
        vec4 _59 = _17.taps[_49];
        vec2 _65 = _9 * _59.x;
        vec2 _72 = _9 * _59.z;
        _27 += ((texture(inTexture, texCoord - _65) + texture(inTexture, texCoord + _65)) * _59.y);
        _27 += ((texture(inTexture, texCoord - _72) + texture(inTexture, texCoord + _72)) * _59.w);
    }
    if ((_17.tapCount & 1) == 1)
    {
        vec4 _120 = _17.taps[_43];
        vec2 _124 = _9 * _120.x;
        _27 += ((texture(inTexture, texCoord - _124) + texture(inTexture, texCoord + _124)) * _120.y);
    }
    fragColor = _27;
}

