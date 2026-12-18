#version 330

const vec2 _23[4] = vec2[](vec2(0.0), vec2(0.0, 1.0), vec2(1.0), vec2(1.0, 0.0));

layout(std140) uniform Projection
{
    mat4 ProjMat;
} _44;

layout(std140) uniform DynamicTransforms
{
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
} _51;

layout(location = 0) in vec3 Position;
out vec2 fragCoord;
out vec2 texCoord;
layout(location = 1) in vec2 UV0;
out vec4 vertexColor;
layout(location = 2) in vec4 Color;

vec2 _12(int _11)
{
    return _23[_11 % 4];
}

void main()
{
    gl_Position = (_44.ProjMat * _51.ModelViewMat) * vec4(Position, 1.0);
    int _69 = gl_VertexID;
    fragCoord = _12(_69);
    texCoord = UV0;
    vertexColor = Color;
}

