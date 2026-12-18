#version 330

uniform sampler2D sourceTexture;

layout(location = 0) out float alphaCoverage;
in vec2 texCoord;

void main()
{
    alphaCoverage = texture(sourceTexture, texCoord).w;
}

