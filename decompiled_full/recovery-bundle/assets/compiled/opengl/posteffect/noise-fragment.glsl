#version 330

layout(std140) uniform FragmentCustomUniforms
{
    int noiseType;
    float density;
    vec2 noiseSize;
    vec4 primaryColor;
    vec4 secondaryColor;
    float multitoneOpacity;
} _51;

uniform sampler2D sourceTexture;

in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

float _13(vec2 _11, float _12)
{
    return fract(sin(dot(_11 + vec2(_12), vec2(12.98980045318603515625, 78.233001708984375))) * 43758.546875);
}

void main()
{
    float _29 = texture(sourceTexture, texCoord).w;
    vec2 _43 = floor(gl_FragCoord.xy / max(_51.noiseSize, vec2(1.0)));
    vec2 _63 = _43;
    float _65 = 0.0;
    float _61 = _13(_63, _65);
    vec2 _69 = _43;
    float _71 = 73.0;
    float _67 = step(_13(_69, _71), clamp(_51.density, 0.0, 1.0));
    vec3 _89;
    float _108;
    if (_51.noiseType == 2)
    {
        vec2 _92 = _43;
        float _94 = 17.0;
        vec2 _97 = _43;
        float _99 = 41.0;
        _89 = vec3(_61, _13(_92, _94), _13(_97, _99)) * _51.primaryColor.xyz;
        _108 = _51.primaryColor.w * _51.multitoneOpacity;
    }
    else
    {
        if (_51.noiseType == 1)
        {
            vec4 _122 = mix(_51.secondaryColor, _51.primaryColor, vec4(_61));
            _89 = _122.xyz;
            _108 = _122.w;
        }
        else
        {
            _89 = vec3(_61) * _51.primaryColor.xyz;
            _108 = _51.primaryColor.w;
        }
    }
    float _144 = (_67 * _108) * _29;
    fragColor = vec4(_89 * _144, _144);
}

