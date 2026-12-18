#version 330

layout(std140) uniform Projection
{
    mat4 ProjMat;
} _61;

layout(std140) uniform DynamicTransforms
{
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
} _67;

layout(location = 1) in vec4 InstanceTransform0;
layout(location = 0) in vec3 Position;
layout(location = 2) in vec4 InstanceTransform1Size;
out vec2 fragCoord;
flat out vec2 shapeSize;
flat out vec4 cornerRadii;
layout(location = 3) in vec4 InstanceCornerRadii;
flat out vec4 shapeStyle;
layout(location = 4) in vec4 InstanceStyle;
flat out vec4 shapeColor;
layout(location = 5) in vec4 InstanceColor;
out vec2 textureCoord;
layout(location = 6) in vec4 InstanceUvRect;
flat out vec4 textureData;
layout(location = 7) in vec4 InstanceTextureData;
out vec2 canvasPosition;
flat out vec4 clipRect;
layout(location = 8) in vec4 InstanceClipRect;
flat out uvec4 clipCorners;
layout(location = 15) in uvec4 InstanceClipCorners;
flat out vec4 effectData;
layout(location = 9) in vec4 InstanceEffectData;
flat out vec4 gradientTopLeft;
layout(location = 10) in vec4 InstanceGradientTopLeft;
flat out vec4 gradientBottomLeft;
layout(location = 11) in vec4 InstanceGradientBottomLeft;
flat out vec4 gradientTopRight;
layout(location = 14) in vec4 InstanceLiquidLighting;
layout(location = 12) in vec4 InstanceGradientTopRight;
flat out vec4 gradientBottomRight;
layout(location = 13) in vec4 InstanceGradientBottomRight;
flat out vec4 liquidModulator;

void main()
{
    vec2 _9 = vec2(((InstanceTransform0.x * Position.x) + (InstanceTransform0.y * Position.y)) + InstanceTransform0.z, ((InstanceTransform0.w * Position.x) + (InstanceTransform1Size.x * Position.y)) + InstanceTransform1Size.y);
    gl_Position = (_61.ProjMat * _67.ModelViewMat) * vec4(_9, 0.0, 1.0);
    fragCoord = Position.xy;
    shapeSize = InstanceTransform1Size.zw;
    cornerRadii = InstanceCornerRadii;
    shapeStyle = InstanceStyle;
    shapeColor = InstanceColor;
    textureCoord = mix(InstanceUvRect.xy, InstanceUvRect.zw, Position.xy);
    textureData = InstanceTextureData;
    canvasPosition = _9;
    clipRect = InstanceClipRect;
    clipCorners = InstanceClipCorners;
    effectData = InstanceEffectData;
    bool _128 = InstanceTextureData.y > 4.5;
    bool _135;
    if (_128)
    {
        _135 = InstanceTextureData.y < 5.5;
    }
    else
    {
        _135 = _128;
    }
    bool _124 = _135;
    bool _139 = InstanceTextureData.y > 5.5;
    bool _146;
    if (_139)
    {
        _146 = InstanceTextureData.y < 6.5;
    }
    else
    {
        _146 = _139;
    }
    bool _161;
    if (!_146)
    {
        bool _153 = InstanceTextureData.y > 7.5;
        bool _160;
        if (_153)
        {
            _160 = InstanceTextureData.y < 8.5;
        }
        else
        {
            _160 = _153;
        }
        _161 = _160;
    }
    else
    {
        _161 = _146;
    }
    bool _136 = _161;
    bool _165 = InstanceTextureData.y > 8.5;
    bool _172;
    if (_165)
    {
        _172 = InstanceTextureData.y < 9.5;
    }
    else
    {
        _172 = _165;
    }
    bool _162 = _172;
    gradientTopLeft = InstanceGradientTopLeft;
    bvec4 _184 = bvec4(_124 || _136);
    gradientBottomLeft = vec4(_184.x ? InstanceUvRect.x : InstanceGradientBottomLeft.x, _184.y ? InstanceUvRect.y : InstanceGradientBottomLeft.y, _184.z ? InstanceUvRect.z : InstanceGradientBottomLeft.z, _184.w ? InstanceUvRect.w : InstanceGradientBottomLeft.w);
    vec4 _189;
    if (_124)
    {
        _189 = vec4(InstanceLiquidLighting.xyz, atan(InstanceTransform0.w, InstanceTransform0.x));
    }
    else
    {
        bvec4 _209 = bvec4(_162);
        _189 = vec4(_209.x ? InstanceLiquidLighting.x : InstanceGradientTopRight.x, _209.y ? InstanceLiquidLighting.y : InstanceGradientTopRight.y, _209.z ? InstanceLiquidLighting.z : InstanceGradientTopRight.z, _209.w ? InstanceLiquidLighting.w : InstanceGradientTopRight.w);
    }
    gradientTopRight = _189;
    gradientBottomRight = InstanceGradientBottomRight;
    bvec4 _219 = bvec4(_124);
    liquidModulator = vec4(_219.x ? InstanceGradientBottomLeft.x : vec4(1.0).x, _219.y ? InstanceGradientBottomLeft.y : vec4(1.0).y, _219.z ? InstanceGradientBottomLeft.z : vec4(1.0).z, _219.w ? InstanceGradientBottomLeft.w : vec4(1.0).w);
}

