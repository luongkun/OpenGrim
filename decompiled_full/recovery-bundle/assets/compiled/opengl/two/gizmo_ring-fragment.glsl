#version 330

layout(std140) uniform FragmentCustomUniforms
{
    vec2 size;
    mat3 conic;
    float thickness;
    vec4 colorModulator;
} _40;

in vec2 fragCoord;
in vec4 vertexColor;
layout(location = 0) out vec4 fragColor;

float _10(float _9)
{
    float _12 = max(fwidth(_9), 9.9999997473787516355514526367188e-06);
    return 1.0 - smoothstep((-0.5) * _12, 0.5 * _12, _9);
}

void main()
{
    vec2 _31 = fragCoord * _40.size;
    vec3 _48 = vec3(_31, 1.0);
    vec3 _53 = _40.conic * _48;
    float _60 = dot(_48, _53);
    float _64 = max(length(_53.xy * 2.0), 9.9999999747524270787835121154785e-07);
    float _72 = (abs(_60) / _64) - (_40.thickness * 0.5);
    float _84 = _72;
    float _83 = _10(_84);
    vec4 _88 = vec4(vertexColor.xyz, vertexColor.w * _83);
    if (_88.w <= 0.0)
    {
        discard;
    }
    fragColor = _88 * _40.colorModulator;
}

