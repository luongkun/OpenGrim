#version 330

layout(std140) uniform FragmentCustomUniforms
{
    vec2 boundsMinimum;
    vec2 boundsMaximum;
    vec2 startOffset;
    vec2 endOffset;
    float startRadius;
    float endRadius;
} _12;

in vec2 texCoord;
layout(location = 0) out float blurRadius;

void main()
{
    vec2 _9 = max(_12.boundsMaximum - _12.boundsMinimum, vec2(9.9999997473787516355514526367188e-06));
    vec2 _25 = (texCoord - _12.boundsMinimum) / _9;
    vec2 _34 = _12.endOffset - _12.startOffset;
    float _43 = max(dot(_34, _34), 9.9999997473787516355514526367188e-06);
    float _48 = dot(_25 - _12.startOffset, _34) / _43;
    blurRadius = mix(_12.startRadius, _12.endRadius, clamp(_48, 0.0, 1.0));
}

