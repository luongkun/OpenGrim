#version 330

layout(std140) uniform VertexCustomUniforms
{
    vec2 normalizedHalfSize;
} _20;

layout(std140) uniform Projection
{
    mat4 ProjMat;
} _39;

layout(std140) uniform DynamicTransforms
{
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
} _46;

out vec2 normalizedShadowCoordinate;
layout(location = 1) in vec2 UV0;
layout(location = 0) in vec3 Position;

void main()
{
    normalizedShadowCoordinate = ((UV0 * 2.0) - vec2(1.0)) * (_20.normalizedHalfSize + vec2(1.0));
    gl_Position = (_39.ProjMat * _46.ModelViewMat) * vec4(Position, 1.0);
}

