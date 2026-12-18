#version 330

layout(std140) uniform DynamicTransforms
{
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
} _42;

uniform sampler2D Sampler0;

in vec2 texCoord;
in vec4 vertexColor;
layout(location = 0) out vec4 fragColor;
in vec2 lightCoord;

void main()
{
    vec4 _9 = texture(Sampler0, texCoord) * vertexColor;
    if (_9.w == 0.0)
    {
        discard;
    }
    fragColor = _9 * _42.ColorModulator;
}

