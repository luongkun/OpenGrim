#version 330

layout(location = 0) out vec4 fragColor;
in vec4 vertexColor;

void main()
{
    fragColor = vec4(1.0, 1.0, 1.0, vertexColor.w);
}

