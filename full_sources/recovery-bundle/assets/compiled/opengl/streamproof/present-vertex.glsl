#version 330

out vec2 uv;
layout(location = 0) in vec2 pos;

void main()
{
    uv = (pos * 0.5) + vec2(0.5);
    gl_Position = vec4(pos, 0.0, 1.0);
}

