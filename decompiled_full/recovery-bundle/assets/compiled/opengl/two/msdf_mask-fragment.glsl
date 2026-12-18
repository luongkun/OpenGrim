#version 330

layout(std140) uniform FragmentCustomUniforms
{
    float range;
    float thickness;
    float smoothness;
    int coverageMode;
    float strokeWidth;
} _83;

uniform sampler2D Sampler0;

in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

float _17(vec2 _14, ivec2 _15, float _16)
{
    vec2 _31 = fwidth(_14) * vec2(_15);
    return max(_16 * inversesqrt(max(dot(_31, _31), 9.9999999600419720025001879548654e-13)), 1.0);
}

float _24(vec4 _22, float _23)
{
    float _49 = max(min(_22.x, _22.y), min(max(_22.x, _22.y), _22.z));
    float _68 = smoothstep(2.0, 4.0, _23);
    return mix(_22.w, _49, _68);
}

float _29(float _27, float _28)
{
    return smoothstep(-_83.smoothness, _83.smoothness, _27 + _28);
}

void main()
{
    vec4 _97 = texture(Sampler0, texCoord);
    vec2 _112 = texCoord;
    ivec2 _114 = textureSize(Sampler0, 0);
    float _115 = _83.range;
    float _107 = _17(_112, _114, _115);
    vec4 _120 = _97;
    float _122 = _107;
    float _119 = (_24(_120, _122) - 0.5) + _83.thickness;
    float _131 = _119 * _107;
    float _135 = ((_97.w - 0.5) + _83.thickness) * _107;
    float _146 = _131;
    float _148 = 0.0;
    float _144 = _29(_146, _148);
    float _150 = _144;
    if (_83.coverageMode == 1)
    {
        float _165 = _135;
        float _167 = -_83.strokeWidth;
        _150 = _144 - _29(_165, _167);
    }
    else
    {
        if (_83.coverageMode == 2)
        {
            float _176 = _83.strokeWidth * 0.5;
            float _180 = _135;
            float _182 = _176;
            float _187 = _135;
            float _189 = -_176;
            _150 = _29(_180, _182) - _29(_187, _189);
        }
        else
        {
            if (_83.coverageMode == 3)
            {
                float _198 = _135;
                float _200 = _83.strokeWidth;
                _150 = _29(_198, _200) - _144;
            }
        }
    }
    fragColor = vec4(1.0, 1.0, 1.0, clamp(_150, 0.0, 1.0));
}

