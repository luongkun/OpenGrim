#version 330

layout(std140) uniform FragmentCustomUniforms
{
    vec4 colorModulator;
    float revealProgress;
    float revealedAlpha;
    float hiddenAlpha;
    float edgeSoftness;
} _22;

uniform sampler2D Sampler0;

in vec2 texCoord;
in float revealValue;
layout(location = 0) out vec4 fragColor;

void main()
{
    vec4 _9 = texture(Sampler0, texCoord) * _22.colorModulator;
    float _39;
    if (_22.edgeSoftness <= 9.9999997473787516355514526367188e-05)
    {
        _39 = step(revealValue, _22.revealProgress);
    }
    else
    {
        _39 = 1.0 - smoothstep(_22.revealProgress - _22.edgeSoftness, _22.revealProgress + _22.edgeSoftness, revealValue);
    }
    float _62 = mix(_22.hiddenAlpha, _22.revealedAlpha, _39);
    _9.w *= _62;
    if (_9.w <= 0.001000000047497451305389404296875)
    {
        discard;
    }
    fragColor = _9;
}

