#version 330

uniform sampler2D inTexture;

layout(location = 0) out vec4 fragColor;
in vec2 texCoord;

void main()
{
    fragColor = vec4(texture(inTexture, texCoord).xyz, 1.0);
}

