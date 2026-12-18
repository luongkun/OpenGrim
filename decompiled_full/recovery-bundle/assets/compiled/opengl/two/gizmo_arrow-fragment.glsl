#version 330

layout(std140) uniform FragmentCustomUniforms
{
    vec2 size;
    vec2 start;
    vec2 end;
    float thickness;
    float headLength;
    float headWidth;
    vec4 colorModulator;
} _222;

in vec2 fragCoord;
in vec4 vertexColor;
layout(location = 0) out vec4 fragColor;

float _18(vec2 _15, vec2 _16, vec2 _17)
{
    vec2 _44 = _15 - _16;
    vec2 _48 = _17 - _16;
    float _52 = clamp(dot(_44, _48) / max(dot(_48, _48), 9.9999999747524270787835121154785e-07), 0.0, 1.0);
    return length(_44 - (_48 * _52));
}

float _25(vec2 _21, vec2 _22, vec2 _23, vec2 _24)
{
    vec2 _72 = _23 - _22;
    vec2 _76 = _24 - _23;
    vec2 _80 = _22 - _24;
    vec2 _84 = _21 - _22;
    vec2 _88 = _21 - _23;
    vec2 _92 = _21 - _24;
    vec2 _96 = _84 - (_72 * clamp(dot(_84, _72) / dot(_72, _72), 0.0, 1.0));
    vec2 _109 = _88 - (_76 * clamp(dot(_88, _76) / dot(_76, _76), 0.0, 1.0));
    vec2 _122 = _92 - (_80 * clamp(dot(_92, _80) / dot(_80, _80), 0.0, 1.0));
    float _135 = sign((_72.x * _80.y) - (_72.y * _80.x));
    vec2 _151 = min(min(vec2(dot(_96, _96), _135 * ((_84.x * _72.y) - (_84.y * _72.x))), vec2(dot(_109, _109), _135 * ((_88.x * _76.y) - (_88.y * _76.x)))), vec2(dot(_122, _122), _135 * ((_92.x * _80.y) - (_92.y * _80.x))));
    return (-sqrt(_151.x)) * sign(_151.y);
}

float _10(float _9)
{
    float _27 = max(fwidth(_9), 9.9999997473787516355514526367188e-06);
    return 1.0 - smoothstep((-0.5) * _27, 0.5 * _27, _9);
}

void main()
{
    vec2 _215 = fragCoord * _222.size;
    vec2 _229 = _222.end - _222.start;
    float _237 = max(length(_229), 9.9999997473787516355514526367188e-05);
    vec2 _242 = _229 / vec2(_237);
    vec2 _247 = vec2(-_242.y, _242.x);
    float _254 = min(_222.headLength, _237 * 0.89999997615814208984375);
    vec2 _263 = _222.end - (_242 * _254);
    float _270 = max(_222.headWidth, _222.thickness) * 0.5;
    vec2 _280 = _215;
    vec2 _282 = _222.start;
    vec2 _285 = _263;
    float _279 = _18(_280, _282, _285) - (_222.thickness * 0.5);
    vec2 _303 = _215;
    vec2 _305 = _222.end;
    vec2 _308 = _263 + (_247 * _270);
    vec2 _309 = _263 - (_247 * _270);
    float _292 = _25(_303, _305, _308, _309);
    float _315 = min(_279, _292);
    float _311 = _10(_315);
    vec4 _318 = vec4(vertexColor.xyz, vertexColor.w * _311);
    if (_318.w <= 0.0)
    {
        discard;
    }
    fragColor = _318 * _222.colorModulator;
}

