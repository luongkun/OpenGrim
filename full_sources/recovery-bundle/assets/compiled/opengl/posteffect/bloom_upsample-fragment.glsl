#version 330

layout(std140) uniform FragmentCustomUniforms
{
    float levelWeight;
} _220;

uniform sampler2D inTexture;

layout(location = 0) out vec4 fragColor;
in vec2 texCoord;

vec4 _11(float _10)
{
    vec4 _24 = vec4(1.0, 2.0, 3.0, 4.0) - vec4(_10);
    vec4 _33 = (_24 * _24) * _24;
    float _39 = _33.x;
    float _44 = _33.y - (4.0 * _33.x);
    float _52 = (_33.z - (4.0 * _33.y)) + (6.0 * _33.x);
    float _65 = ((6.0 - _39) - _44) - _52;
    return vec4(_39, _44, _52, _65) * 0.16666667163372039794921875;
}

vec4 _21(sampler2D _19, vec2 _20)
{
    vec2 _81 = vec2(textureSize(_19, 0));
    vec2 _89 = vec2(1.0) / _81;
    vec2 _93 = (_20 * _81) - vec2(0.5);
    vec2 _100 = fract(_93);
    _93 -= _100;
    float _107 = _100.x;
    vec4 _106 = _11(_107);
    float _112 = _100.y;
    vec4 _111 = _11(_112);
    vec4 _116 = _93.xxyy + vec4(-0.5, 1.5, -0.5, 1.5);
    vec4 _123 = vec4(_106.xz + _106.yw, _111.xz + _111.yw);
    vec4 _139 = (_116 + (vec4(_106.yw, _111.yw) / _123)) * _89.xxyy;
    vec4 _156 = texture(_19, _139.xz);
    vec4 _161 = texture(_19, _139.yz);
    vec4 _166 = texture(_19, _139.xw);
    vec4 _171 = texture(_19, _139.yw);
    float _176 = _123.x / (_123.x + _123.y);
    float _185 = _123.z / (_123.z + _123.w);
    return mix(mix(_171, _166, vec4(_176)), mix(_161, _156, vec4(_176)), vec4(_185));
}

void main()
{
    vec2 _215 = texCoord;
    fragColor = _21(inTexture, _215) * _220.levelWeight;
}

