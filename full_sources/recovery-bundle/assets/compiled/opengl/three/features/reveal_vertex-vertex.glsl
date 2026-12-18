#version 330

layout(std140) uniform Projection
{
    mat4 ProjMat;
} _33;

layout(std140) uniform DynamicTransforms
{
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
} _40;

out vec2 texCoord;
layout(location = 1) in vec2 UV0;
out float revealValue;
layout(location = 2) in vec4 Color;
layout(location = 0) in vec3 Position;

void main()
{
    texCoord = UV0;
    revealValue = Color.x;
    gl_Position = (_33.ProjMat * _40.ModelViewMat) * vec4(Position, 1.0);
}

