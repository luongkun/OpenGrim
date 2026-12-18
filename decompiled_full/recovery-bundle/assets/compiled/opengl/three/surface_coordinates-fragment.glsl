#version 330

uniform sampler2D Sampler0;

in vec2 texCoord;
in vec3 modelPosition;
layout(location = 0) out vec4 fragColor;

void main()
{
    if (texture(Sampler0, texCoord).w < 0.00999999977648258209228515625)
    {
        discard;
    }
    vec2 _28 = vec2(0.5, 1.0) + (vec2(modelPosition.x + (modelPosition.z * 0.3499999940395355224609375), (-modelPosition.y) + (modelPosition.z * 0.20000000298023223876953125)) * 0.5);
    fragColor = vec4(_28, 0.0, 1.0);
}

