#version 330

layout(std140) uniform FragmentCustomUniforms
{
    int maskType;
    int inverted;
    int binaryMask;
    int opaqueSource;
    float maskOpacity;
} _16;

uniform sampler2D sourceTexture;
uniform sampler2D maskTexture;

in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

float _11(vec4 _10)
{
    if (_16.maskType == 2)
    {
        vec3 _36;
        if (_10.w > 0.0)
        {
            _36 = _10.xyz / vec3(_10.w);
        }
        else
        {
            _36 = vec3(0.0);
        }
        vec3 _28 = _36;
        return dot(_28, vec3(0.2125999927520751953125, 0.715200006961822509765625, 0.072200000286102294921875)) * _10.w;
    }
    if (_16.maskType == 1)
    {
        return _10.x;
    }
    return _10.w;
}

void main()
{
    vec4 _72 = texture(sourceTexture, texCoord);
    vec4 _88 = texture(maskTexture, texCoord);
    float _83 = clamp(_11(_88) * _16.maskOpacity, 0.0, 1.0);
    if (_16.binaryMask == 1)
    {
        _83 = step(0.5, _83);
    }
    if (_16.inverted == 1)
    {
        _83 = 1.0 - _83;
    }
    vec4 _118;
    if (_16.opaqueSource == 1)
    {
        _118 = vec4(_72.xyz * _83, _83);
    }
    else
    {
        _118 = _72 * _83;
    }
    fragColor = _118;
}

