#version 330

layout(std140) uniform Projection
{
    mat4 ProjMat;
} _43;

layout(std140) uniform DynamicTransforms
{
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
} _60;

layout(std140) uniform VertexCustomUniforms
{
    vec2 ScreenSize;
} _108;

layout(location = 3) in vec4 InstanceModel0;
layout(location = 4) in vec4 InstanceModel1;
layout(location = 5) in vec4 InstanceModel2;
layout(location = 7) in vec4 InstanceParams;
layout(location = 0) in vec3 Position;
out vec2 paintCoord;
layout(location = 1) in vec2 UV0;
out vec4 vertexColor;
layout(location = 2) in vec4 Color;
layout(location = 6) in vec4 InstanceColor;
noperspective out float lineSide;
flat out float lineHalfWidth;

void main()
{
    vec3 _9 = vec3(InstanceModel0.w, InstanceModel1.w, InstanceModel2.w);
    vec3 _25 = vec3(InstanceModel0.x, InstanceModel1.x, InstanceModel2.x);
    vec3 _34 = _9 + _25;
    vec4 _39 = ((_43.ProjMat * mat4(vec4(0.99609375, 0.0, 0.0, 0.0), vec4(0.0, 0.99609375, 0.0, 0.0), vec4(0.0, 0.0, 0.99609375, 0.0), vec4(0.0, 0.0, 0.0, 1.0))) * _60.ModelViewMat) * vec4(_9, 1.0);
    vec4 _70 = ((_43.ProjMat * mat4(vec4(0.99609375, 0.0, 0.0, 0.0), vec4(0.0, 0.99609375, 0.0, 0.0), vec4(0.0, 0.0, 0.99609375, 0.0), vec4(0.0, 0.0, 0.0, 1.0))) * _60.ModelViewMat) * vec4(_34, 1.0);
    vec3 _83 = _39.xyz / vec3(_39.w);
    vec3 _91 = _70.xyz / vec3(_70.w);
    vec2 _100 = normalize((_91.xy - _83.xy) * _108.ScreenSize);
    vec2 _114 = vec2(-_100.y, _100.x);
    float _122 = InstanceParams.x;
    float _126 = (_122 * 0.5) + 1.0;
    vec2 _131 = ((_114 * _126) * 2.0) / _108.ScreenSize;
    if (_131.x < 0.0)
    {
        _131 *= (-1.0);
    }
    float _149 = (Position.y >= 0.0) ? 1.0 : (-1.0);
    vec3 _156 = mix(_83, _91, vec3(Position.x));
    float _163 = mix(_39.w, _70.w, Position.x);
    gl_Position = vec4((_156 + vec3(_131 * _149, 0.0)) * _163, _163);
    paintCoord = vec2(mix(InstanceParams.y, InstanceParams.z, Position.x), UV0.y);
    vertexColor = Color * InstanceColor;
    lineSide = _149 * _126;
    lineHalfWidth = _122 * 0.5;
}

