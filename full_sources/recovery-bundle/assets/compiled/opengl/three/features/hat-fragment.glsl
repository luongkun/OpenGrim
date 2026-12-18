#version 330

in vec2 texCoord;
layout(location = 0) out vec4 fragColor;
in vec4 vertexColor;

float _11(float _9, float _10)
{
    float _13 = min(max(fwidth(_9), 9.9999997473787516355514526367188e-06), _10);
    return 1.0 - smoothstep((-0.5) * _13, 0.5 * _13, _9);
}

void main()
{
    float _43 = texCoord.x - 1.0;
    float _44 = 0.00999999977648258209228515625;
    float _32 = _11(_43, _44);
    if (_32 <= 0.0)
    {
        discard;
    }
    fragColor = vec4(vertexColor.xyz, vertexColor.w * _32);
}

