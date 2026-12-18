#version 330

layout(std140) uniform DynamicTransforms
{
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
} _70;

layout(std140) uniform Projection
{
    mat4 ProjMat;
} _115;

layout(location = 0) in vec3 Position;
layout(location = 5) in vec4 InstanceCenter;
layout(location = 6) in vec4 InstanceAxisX;
layout(location = 7) in vec4 InstanceAxisZ;
out vec2 localCoord;
out vec3 viewPoint;
out vec4 lensTint;
layout(location = 9) in vec4 InstanceColor;
flat out vec3 viewToLens0;
layout(location = 1) in vec4 InstanceLens0;
flat out vec3 viewToLens1;
layout(location = 2) in vec4 InstanceLens1;
flat out vec3 viewToLens2;
layout(location = 3) in vec4 InstanceLens2;
flat out vec3 lensCenterView;
flat out vec3 planeAxisX;
flat out vec3 planeAxisZ;
flat out vec4 lensParams;
flat out vec2 lensRing;
layout(location = 8) in vec4 InstanceRing;
layout(location = 4) in vec4 InstanceLens3;

void main()
{
    vec2 _9 = (Position.xy * 2.0) - vec2(1.0);
    vec3 _21 = InstanceCenter.xyz;
    vec3 _27 = InstanceAxisX.xyz;
    vec3 _31 = InstanceAxisZ.xyz;
    localCoord = _9;
    viewPoint = (_21 + ((_27 * _9.x) * InstanceCenter.w)) + ((_31 * _9.y) * InstanceCenter.w);
    lensTint = InstanceColor * _70.ColorModulator;
    viewToLens0 = InstanceLens0.xyz;
    viewToLens1 = InstanceLens1.xyz;
    viewToLens2 = InstanceLens2.xyz;
    lensCenterView = _21;
    planeAxisX = _27;
    planeAxisZ = _31;
    lensParams = vec4(InstanceCenter.w, InstanceAxisX.w, InstanceAxisZ.w, 0.0);
    lensRing = InstanceRing.xy;
    gl_Position = _115.ProjMat * vec4(viewPoint, 1.0);
}

