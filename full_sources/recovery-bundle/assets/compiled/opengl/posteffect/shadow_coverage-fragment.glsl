#version 330

layout(std140) uniform FragmentCustomUniforms
{
    int innerShadow;
    int originalMaskIsAlpha;
    int showShadowBehindNode;
} _25;

uniform sampler2D originalMaskTexture;
uniform sampler2D blurredMaskTexture;

in vec2 texCoord;
layout(location = 0) out float shadowCoverage;

void main()
{
    vec4 _9 = texture(originalMaskTexture, texCoord);
    float _32;
    if (_25.originalMaskIsAlpha == 1)
    {
        _32 = _9.w;
    }
    else
    {
        _32 = _9.x;
    }
    float _21 = _32;
    float _44 = texture(blurredMaskTexture, texCoord).x;
    float _56;
    if (_25.innerShadow == 1)
    {
        _56 = _21 * (1.0 - _44);
    }
    else
    {
        float _70;
        if (_25.showShadowBehindNode == 1)
        {
            _70 = 1.0;
        }
        else
        {
            _70 = 1.0 - _21;
        }
        _56 = _44 * _70;
    }
    shadowCoverage = _56;
}

