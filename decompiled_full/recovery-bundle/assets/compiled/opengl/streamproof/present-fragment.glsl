#version 330

uniform sampler2D Sampler0;

in vec2 uv;
layout(location = 0) out vec4 color;

void main()
{
    vec4 _9 = texture(Sampler0, uv);
    color = vec4(_9.xyz, 1.0);
}

