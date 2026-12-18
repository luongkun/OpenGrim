#version 330

layout(std140) uniform Projection
{
    mat4 ProjMat;
} _19;

layout(std140) uniform DynamicTransforms
{
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
} _26;

layout(location = 0) in vec3 Position;
out vec4 vertexColor;
layout(location = 1) in vec4 Color;
out vec2 texCoord;
layout(location = 2) in vec2 UV0;
out vec2 lightCoord;
layout(location = 3) in vec2 UV2;

void main()
{
    gl_Position = (_19.ProjMat * _26.ModelViewMat) * vec4(Position, 1.0);
    vertexColor = Color;
    texCoord = UV0;
    lightCoord = UV2;
}

