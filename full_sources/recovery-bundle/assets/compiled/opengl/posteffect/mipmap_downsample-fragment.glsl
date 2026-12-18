#version 330

uniform sampler2D inTexture;

layout(location = 0) out vec4 fragColor;
in vec2 texCoord;

void main()
{
    vec2 _9 = vec2(0.25) / vec2(textureSize(inTexture, 0));
    fragColor = (((texture(inTexture, texCoord + vec2(-_9.x, -_9.y)) + texture(inTexture, texCoord + vec2(_9.x, -_9.y))) + texture(inTexture, texCoord + vec2(-_9.x, _9.y))) + texture(inTexture, texCoord + vec2(_9.x, _9.y))) * 0.25;
}

