#version 330

layout(std140) uniform FragmentCustomUniforms
{
    float layerOpacity;
} _22;

uniform sampler2D inTexture;

layout(location = 0) out vec4 fragColor;
in vec2 texCoord;

void main()
{
    fragColor = texture(inTexture, texCoord) * clamp(_22.layerOpacity, 0.0, 1.0);
}

