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

layout(std140) uniform VertexCustomUniforms
{
    mat4 surfaceTransform;
} _51;

layout(location = 0) in vec3 Position;
out vec2 texCoord;
layout(location = 1) in vec2 UV0;
out vec3 modelPosition;

void main()
{
    gl_Position = (_19.ProjMat * _26.ModelViewMat) * vec4(Position, 1.0);
    texCoord = UV0;
    modelPosition = (_51.surfaceTransform * vec4(Position, 1.0)).xyz;
}

