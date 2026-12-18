#version 330

layout(std140) uniform FragmentCustomUniforms
{
    vec2 size;
    vec2 p0;
    vec2 p1;
    vec2 p2;
    vec2 p3;
    float thickness;
    float smoothness;
    vec4 colorModulator;
} _37;

in vec2 fragCoord;
in vec4 vertexColor;
layout(location = 0) out vec4 fragColor;

vec2 _11(float _10)
{
    float _19 = 1.0 - _10;
    float _23 = _19 * _19;
    float _27 = _10 * _10;
    return (((_37.p0 * (_23 * _19)) + (_37.p1 * ((3.0 * _23) * _10))) + (_37.p2 * ((3.0 * _19) * _27))) + (_37.p3 * (_27 * _10));
}

vec2 _14(float _13)
{
    float _73 = 1.0 - _13;
    return (((_37.p1 - _37.p0) * ((3.0 * _73) * _73)) + ((_37.p2 - _37.p1) * ((6.0 * _73) * _13))) + ((_37.p3 - _37.p2) * ((3.0 * _13) * _13));
}

vec2 _17(float _16)
{
    float _111 = 1.0 - _16;
    return (((_37.p2 - (_37.p1 * 2.0)) + _37.p0) * (6.0 * _111)) + (((_37.p3 - (_37.p2 * 2.0)) + _37.p1) * (6.0 * _16));
}

void main()
{
    vec2 _143 = fragCoord * _37.size;
    float _151 = 0.0;
    float _153 = 10000000000.0;
    for (int _156 = 0; _156 <= 64; _156++)
    {
        float _166 = float(_156) / 64.0;
        float _173 = _166;
        float _171 = distance(_143, _11(_173));
        if (_171 < _153)
        {
            _153 = _171;
            _151 = _166;
        }
    }
    for (int _186 = 0; _186 < 4; _186++)
    {
        float _195 = _151;
        vec2 _194 = _11(_195);
        float _199 = _151;
        vec2 _198 = _14(_199);
        float _203 = _151;
        vec2 _202 = _17(_203);
        vec2 _206 = _194 - _143;
        float _210 = dot(_206, _198);
        float _214 = dot(_198, _198) + dot(_206, _202);
        if (abs(_214) > 9.9999999747524270787835121154785e-07)
        {
            _151 = clamp(_151 - (_210 / _214), 0.0, 1.0);
        }
    }
    float _238 = _151;
    float _236 = distance(_143, _11(_238));
    float _242 = _37.thickness * 0.5;
    float _249 = max(_37.smoothness, 9.9999997473787516355514526367188e-05);
    float _255 = 1.0 - smoothstep(_242 - _249, _242, _236);
    vec4 _264 = vec4(vertexColor.xyz, vertexColor.w * _255);
    if (_264.w == 0.0)
    {
        discard;
    }
    fragColor = _264 * _37.colorModulator;
}

