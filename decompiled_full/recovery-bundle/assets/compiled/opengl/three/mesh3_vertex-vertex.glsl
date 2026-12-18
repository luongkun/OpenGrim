#version 330

layout(std140) uniform Projection
{
    mat4 ProjMat;
} _52;

layout(std140) uniform DynamicTransforms
{
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
} _58;

layout(location = 3) in vec4 InstanceModel0;
layout(location = 0) in vec3 Position;
layout(location = 4) in vec4 InstanceModel1;
layout(location = 5) in vec4 InstanceModel2;
out vec2 texCoord;
layout(location = 1) in vec2 UV0;
out vec4 vertexColor;
layout(location = 2) in vec4 Color;
layout(location = 6) in vec4 InstanceColor;

void main()
{
    vec3 _9 = vec3(dot(InstanceModel0.xyz, Position) + InstanceModel0.w, dot(InstanceModel1.xyz, Position) + InstanceModel1.w, dot(InstanceModel2.xyz, Position) + InstanceModel2.w);
    gl_Position = (_52.ProjMat * _58.ModelViewMat) * vec4(_9, 1.0);
    texCoord = UV0;
    vertexColor = Color * InstanceColor;
}

