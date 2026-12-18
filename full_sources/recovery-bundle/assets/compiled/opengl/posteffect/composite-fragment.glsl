#version 330

layout(std140) uniform FragmentCustomUniforms
{
    int blendMode;
    int hasBackdrop;
    int destinationOpaque;
    int backdropOpaque;
    int sourceMaskMode;
    float layerOpacity;
} _774;

uniform sampler2D sourceTexture;
uniform sampler2D sourceMaskTexture;
uniform sampler2D destinationTexture;
uniform sampler2D backdropTexture;

in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

vec4 _124()
{
    vec4 _761 = texture(sourceTexture, texCoord);
    if (_774.sourceMaskMode == 0)
    {
        return _761;
    }
    float _784 = clamp(texture(sourceMaskTexture, texCoord).x, 0.0, 1.0);
    vec4 _794;
    if (_774.sourceMaskMode == 2)
    {
        _794 = vec4(_761.xyz * _784, _784);
    }
    else
    {
        _794 = _761 * _784;
    }
    return _794;
}

vec4 _121(vec4 _119, int _120)
{
    vec4 _747;
    if (_120 == 1)
    {
        _747 = vec4(_119.xyz, 1.0);
    }
    else
    {
        _747 = _119;
    }
    return _747;
}

vec3 _12(vec3 _10, vec3 _11)
{
    return min(_10, _11);
}

vec3 _16(vec3 _14, vec3 _15)
{
    return _14 * _15;
}

vec3 _20(vec3 _18, vec3 _19)
{
    return max(vec3(0.0), (_18 + _19) - vec3(1.0));
}

float _26(float _24, float _25)
{
    if (_24 >= 1.0)
    {
        return 1.0;
    }
    if (_25 <= 0.0)
    {
        return 0.0;
    }
    return 1.0 - min(1.0, (1.0 - _24) / _25);
}

vec3 _30(vec3 _28, vec3 _29)
{
    float _166 = _28.x;
    float _171 = _29.x;
    float _175 = _28.y;
    float _179 = _29.y;
    float _183 = _28.z;
    float _187 = _29.z;
    return vec3(_26(_166, _171), _26(_175, _179), _26(_183, _187));
}

vec3 _34(vec3 _32, vec3 _33)
{
    return max(_32, _33);
}

vec3 _38(vec3 _36, vec3 _37)
{
    return vec3(1.0) - ((vec3(1.0) - _36) * (vec3(1.0) - _37));
}

vec3 _42(vec3 _40, vec3 _41)
{
    return min(vec3(1.0), _40 + _41);
}

float _46(float _44, float _45)
{
    if (_44 <= 0.0)
    {
        return 0.0;
    }
    if (_45 >= 1.0)
    {
        return 1.0;
    }
    return min(1.0, _44 / (1.0 - _45));
}

vec3 _50(vec3 _48, vec3 _49)
{
    float _234 = _48.x;
    float _237 = _49.x;
    float _241 = _48.y;
    float _244 = _49.y;
    float _248 = _48.z;
    float _251 = _49.z;
    return vec3(_46(_234, _237), _46(_241, _244), _46(_248, _251));
}

vec3 _54(vec3 _52, vec3 _53)
{
    vec3 _258 = (_52 * 2.0) * _53;
    vec3 _264 = vec3(1.0) - (((vec3(1.0) - _52) * 2.0) * (vec3(1.0) - _53));
    return mix(_258, _264, step(vec3(0.5), _52));
}

vec3 _62(vec3 _60, vec3 _61)
{
    vec3 _291 = ((((_60 * 16.0) - vec3(12.0)) * _60) + vec3(4.0)) * _60;
    vec3 _305 = sqrt(max(_60, vec3(0.0)));
    vec3 _309 = mix(_291, _305, step(vec3(0.25), _60));
    vec3 _317 = _60 - (((vec3(1.0) - (_61 * 2.0)) * _60) * (vec3(1.0) - _60));
    vec3 _330 = _60 + (((_61 * 2.0) - vec3(1.0)) * (_309 - _60));
    return mix(_317, _330, step(vec3(0.5), _61));
}

vec3 _58(vec3 _56, vec3 _57)
{
    vec3 _284 = _57;
    vec3 _286 = _56;
    return _54(_284, _286);
}

vec3 _66(vec3 _64, vec3 _65)
{
    return abs(_64 - _65);
}

vec3 _70(vec3 _68, vec3 _69)
{
    return (_68 + _69) - ((_68 * 2.0) * _69);
}

float _77(vec3 _76)
{
    return max(max(_76.x, _76.y), _76.z) - min(min(_76.x, _76.y), _76.z);
}

vec3 _90(vec3 _88, float _89)
{
    float _469 = min(min(_88.x, _88.y), _88.z);
    float _478 = max(max(_88.x, _88.y), _88.z);
    if (_478 <= _469)
    {
        return vec3(0.0);
    }
    return ((_88 - vec3(_469)) * _89) / vec3(_478 - _469);
}

float _74(vec3 _73)
{
    return dot(_73, vec3(0.300000011920928955078125, 0.589999973773956298828125, 0.10999999940395355224609375));
}

vec3 _81(inout vec3 _80)
{
    vec3 _392 = _80;
    float _391 = _74(_392);
    float _395 = min(min(_80.x, _80.y), _80.z);
    float _404 = max(max(_80.x, _80.y), _80.z);
    if (_395 < 0.0)
    {
        _80 = vec3(_391) + (((_80 - vec3(_391)) * _391) / vec3(max(_391 - _395, 9.9999997473787516355514526367188e-06)));
    }
    if (_404 > 1.0)
    {
        _80 = vec3(_391) + (((_80 - vec3(_391)) * (1.0 - _391)) / vec3(max(_404 - _391, 9.9999997473787516355514526367188e-06)));
    }
    return _80;
}

vec3 _86(vec3 _84, float _85)
{
    vec3 _460 = _84;
    vec3 _465 = (_84 + vec3(_85)) - vec3(_74(_460));
    vec3 _466 = _81(_465);
    return _466;
}

vec3 _94(vec3 _92, vec3 _93)
{
    vec3 _506 = _92;
    vec3 _509 = _93;
    float _511 = _77(_506);
    vec3 _513 = _92;
    vec3 _516 = _90(_509, _511);
    float _517 = _74(_513);
    return _86(_516, _517);
}

vec3 _98(vec3 _96, vec3 _97)
{
    vec3 _521 = _97;
    vec3 _524 = _96;
    float _526 = _77(_521);
    vec3 _528 = _96;
    vec3 _531 = _90(_524, _526);
    float _532 = _74(_528);
    return _86(_531, _532);
}

vec3 _102(vec3 _100, vec3 _101)
{
    vec3 _536 = _100;
    vec3 _539 = _101;
    float _541 = _74(_536);
    return _86(_539, _541);
}

vec3 _106(vec3 _104, vec3 _105)
{
    vec3 _545 = _105;
    vec3 _548 = _104;
    float _550 = _74(_545);
    return _86(_548, _550);
}

vec3 _114(int _111, vec3 _112, vec3 _113)
{
    if (_111 == 2)
    {
        vec3 _559 = _112;
        vec3 _561 = _113;
        return _12(_559, _561);
    }
    if (_111 == 3)
    {
        vec3 _570 = _112;
        vec3 _572 = _113;
        return _16(_570, _572);
    }
    if (_111 == 4)
    {
        vec3 _581 = _112;
        vec3 _583 = _113;
        return _20(_581, _583);
    }
    if (_111 == 5)
    {
        vec3 _592 = _112;
        vec3 _594 = _113;
        return _30(_592, _594);
    }
    if (_111 == 6)
    {
        vec3 _603 = _112;
        vec3 _605 = _113;
        return _34(_603, _605);
    }
    if (_111 == 7)
    {
        vec3 _614 = _112;
        vec3 _616 = _113;
        return _38(_614, _616);
    }
    if (_111 == 8)
    {
        vec3 _625 = _112;
        vec3 _627 = _113;
        return _42(_625, _627);
    }
    if (_111 == 9)
    {
        vec3 _636 = _112;
        vec3 _638 = _113;
        return _50(_636, _638);
    }
    if (_111 == 10)
    {
        vec3 _647 = _112;
        vec3 _649 = _113;
        return _54(_647, _649);
    }
    if (_111 == 11)
    {
        vec3 _658 = _112;
        vec3 _660 = _113;
        return _62(_658, _660);
    }
    if (_111 == 12)
    {
        vec3 _669 = _112;
        vec3 _671 = _113;
        return _58(_669, _671);
    }
    if (_111 == 13)
    {
        vec3 _680 = _112;
        vec3 _682 = _113;
        return _66(_680, _682);
    }
    if (_111 == 14)
    {
        vec3 _691 = _112;
        vec3 _693 = _113;
        return _70(_691, _693);
    }
    if (_111 == 15)
    {
        vec3 _702 = _112;
        vec3 _704 = _113;
        return _94(_702, _704);
    }
    if (_111 == 16)
    {
        vec3 _713 = _112;
        vec3 _715 = _113;
        return _98(_713, _715);
    }
    if (_111 == 17)
    {
        vec3 _724 = _112;
        vec3 _726 = _113;
        return _102(_724, _726);
    }
    if (_111 == 18)
    {
        vec3 _735 = _112;
        vec3 _737 = _113;
        return _106(_735, _737);
    }
    return _113;
}

void main()
{
    vec4 _813 = _124() * clamp(_774.layerOpacity, 0.0, 1.0);
    vec4 _825 = texture(destinationTexture, texCoord);
    int _826 = _774.destinationOpaque;
    vec4 _820 = _121(_825, _826);
    vec4 _834;
    if (_774.hasBackdrop == 1)
    {
        vec4 _841 = texture(backdropTexture, texCoord);
        int _842 = _774.backdropOpaque;
        _834 = _121(_841, _842);
    }
    else
    {
        _834 = vec4(0.0);
    }
    vec4 _830 = _834;
    float _849 = _820.w + (_830.w * (1.0 - _820.w));
    vec3 _860 = _820.xyz + (_830.xyz * (1.0 - _820.w));
    vec3 _873;
    if (_849 > 0.0)
    {
        _873 = _860 / vec3(_849);
    }
    else
    {
        _873 = vec3(0.0);
    }
    vec3 _870 = _873;
    vec3 _886;
    if (_813.w > 0.0)
    {
        _886 = _813.xyz / vec3(_813.w);
    }
    else
    {
        _886 = vec3(0.0);
    }
    vec3 _882 = _886;
    int _898 = _774.blendMode;
    vec3 _901 = _870;
    vec3 _903 = _882;
    vec3 _897 = _114(_898, _901, _903);
    vec3 _906 = ((_860 * (1.0 - _813.w)) + (_882 * ((1.0 - _849) * _813.w))) + (_897 * (_813.w * _849));
    float _927 = _813.w + (_820.w * (1.0 - _813.w));
    vec3 _937 = _906 - (_830.xyz * (1.0 - _927));
    fragColor = vec4(clamp(_937, vec3(0.0), vec3(_927)), _927);
}

