#version 330

layout(std140) uniform FragmentCustomUniforms
{
    int gradientFill;
    int gradientType;
    int useGradientTransform;
    int stopCount;
    vec4 stopColors[64];
    float stopOffsets[64];
    float gradientAngle;
    mat3 paintTransform;
    mat4 sceneProjection;
    float refractionStrength;
    float refractionRadius;
    float refractionCurve;
    float dispersionStrength;
    float radialSplay;
    float frostAmount;
    int passMode;
} _234;

uniform sampler2D sceneTexture;
uniform sampler2D frostTexture;

flat in vec3 lensCenterView;
flat in vec3 planeAxisX;
flat in vec4 lensParams;
flat in vec3 planeAxisZ;
flat in vec3 viewToLens0;
flat in vec3 viewToLens1;
flat in vec3 viewToLens2;
in vec4 lensTint;
in vec2 localCoord;
flat in vec2 lensRing;
layout(location = 0) out vec4 fragColor;
in vec3 viewPoint;

float _116(float _114, float _115)
{
    float _905 = max(fwidth(_114), 9.9999997473787516355514526367188e-06);
    return 1.0 - smoothstep(1.0 - min(_905, _115), 1.0, _114);
}

float _25(vec2 _23, mat3 _24)
{
    vec2 _163 = (_24 * vec3(_23, 1.0)).xy;
    return length(_163);
}

float _29(vec2 _27, mat3 _28)
{
    vec2 _175 = (_28 * vec3(_27, 1.0)).xy;
    return fract((atan(_175.y, _175.x) / 6.283185482025146484375) + 1.0);
}

float _33(vec2 _31, mat3 _32)
{
    vec2 _194 = abs((_32 * vec3(_31, 1.0)).xy);
    return _194.x + _194.y;
}

float _21(vec2 _19, mat3 _20)
{
    return (_20 * vec3(_19, 1.0)).x;
}

float _13(vec2 _11, float _12)
{
    vec2 _121 = _11 - vec2(0.5);
    vec2 _126 = vec2(cos(_12), sin(_12));
    float _132 = max(abs(_126.x) + abs(_126.y), 9.9999997473787516355514526367188e-06);
    return (dot(_121, _126) / _132) + 0.5;
}

vec4 _42(float _39, int _40, int _41)
{
    float _210 = clamp(_39, 0.0, 1.0);
    if (_41 <= 0)
    {
        return vec4(1.0);
    }
    bool _223 = _41 == 1;
    bool _241;
    if (!_223)
    {
        _241 = _210 <= _234.stopOffsets[_40];
    }
    else
    {
        _241 = _223;
    }
    if (_241)
    {
        return _234.stopColors[_40];
    }
    float _292;
    for (int _250 = 0; _250 < 63; _250++)
    {
        if (_250 >= (_41 - 1))
        {
            break;
        }
        int _266 = _40 + _250;
        float _270 = _234.stopOffsets[_266];
        float _274 = _234.stopOffsets[_266 + 1];
        if ((_210 >= _270) && (_210 <= _274))
        {
            if (_274 > _270)
            {
                _292 = (_210 - _270) / (_274 - _270);
            }
            else
            {
                _292 = 0.0;
            }
            float _288 = _292;
            return mix(_234.stopColors[_266], _234.stopColors[_266 + 1], vec4(_288));
        }
    }
    return _234.stopColors[(_40 + _41) - 1];
}

vec4 _46(vec2 _45)
{
    float _332;
    if (_234.gradientType == 2)
    {
        vec2 _334 = _45;
        mat3 _336 = _234.paintTransform;
        _332 = _25(_334, _336);
    }
    else
    {
        if (_234.gradientType == 3)
        {
            vec2 _348 = _45;
            mat3 _350 = _234.paintTransform;
            _332 = _29(_348, _350);
        }
        else
        {
            if (_234.gradientType == 4)
            {
                vec2 _360 = _45;
                mat3 _362 = _234.paintTransform;
                _332 = _33(_360, _362);
            }
            else
            {
                float _370;
                if (_234.useGradientTransform == 1)
                {
                    vec2 _373 = _45;
                    mat3 _375 = _234.paintTransform;
                    _370 = _21(_373, _375);
                }
                else
                {
                    vec2 _381 = _45;
                    float _383 = _234.gradientAngle;
                    _370 = _13(_381, _383);
                }
                _332 = _370;
            }
        }
    }
    float _388 = _332;
    int _390 = 0;
    int _391 = _234.stopCount;
    return _42(_388, _390, _391);
}

vec4 _119()
{
    if (_234.gradientFill != 1)
    {
        return lensTint;
    }
    vec2 _936 = clamp((localCoord * 0.5) + vec2(0.5), vec2(0.0), vec2(1.0));
    vec4 _926 = _46(_936);
    return vec4(_926.xyz, _926.w * lensTint.w);
}

vec3 _51(vec3 _50)
{
    float _397 = dot(_50, _50);
    vec3 _408;
    if ((_397 > 1.0000000133514319600180897396058e-10) && (_397 < 1000000015047466219876688855040.0))
    {
        _408 = _50 * inversesqrt(_397);
    }
    else
    {
        _408 = vec3(0.0);
    }
    return _408;
}

vec3 _100(vec2 _99)
{
    if (int(lensParams.z) == 1)
    {
        return normalize(vec3(sign(_99.x), 1.0, sign(_99.y)));
    }
    float _782 = min(dot(_99, _99), 1.0);
    return vec3(_99.x, sqrt(1.0 - _782), _99.y);
}

float _96(vec2 _95)
{
    float _751;
    if (int(lensParams.z) == 1)
    {
        _751 = abs(_95.x) + abs(_95.y);
    }
    else
    {
        _751 = length(_95);
    }
    return _751;
}

float _57(float _54, float _55, float _56)
{
    return clamp((_56 - _54) / max(9.9999997473787516355514526367188e-06, _55 - _54), 0.0, 1.0);
}

vec3 _86(vec3 _83, vec3 _84, float _85)
{
    vec3 _614 = mix(_83, _84, vec3(_234.radialSplay));
    vec3 _606 = _51(_614);
    float _621 = -_234.refractionRadius;
    float _622 = 0.0;
    float _623 = _85;
    float _616 = _57(_621, _622, _623);
    float _626 = smoothstep(0.0, 1.0, _616);
    float _629 = pow(_626, _234.refractionCurve) * _234.refractionRadius;
    float _638 = 0.999000012874603271484375 * _234.refractionRadius;
    float _643 = clamp(_629 * _234.refractionStrength, -_638, _638);
    return ((-_606) * _643) * lensParams.x;
}

vec3 _66(vec3 _64, vec3 _65)
{
    float _454 = (_234.sceneProjection * vec4(_64, 1.0)).w;
    float _464 = (_234.sceneProjection * vec4(_64 + _65, 1.0)).w - _454;
    bool _481 = (_454 + _464) >= 0.0500000007450580596923828125;
    bool _489;
    if (!_481)
    {
        _489 = abs(_464) < 9.9999999747524270787835121154785e-07;
    }
    else
    {
        _489 = _481;
    }
    if (_489)
    {
        return _65;
    }
    return _65 * clamp((0.0500000007450580596923828125 - _454) / _464, 0.0, 1.0);
}

vec2 _61(vec3 _60)
{
    vec4 _432 = _234.sceneProjection * vec4(_60, 1.0);
    return _432.xy / vec2(max(_432.w, 0.0500000007450580596923828125));
}

vec2 _80(vec2 _79)
{
    vec3 _564 = lensCenterView;
    vec2 _561 = _61(_564);
    vec3 _578 = lensCenterView + (planeAxisX * lensParams.x);
    float _567 = length(_61(_578) - _561);
    float _583 = length(_79);
    vec2 _593;
    if ((_583 > _567) && (_583 > 9.999999717180685365747194737196e-10))
    {
        _593 = _79 * (_567 / _583);
    }
    else
    {
        _593 = _79;
    }
    return _593;
}

bool _71(vec2 _70)
{
    bool _507 = all(greaterThanEqual(_70, vec2(0.0)));
    bool _514;
    if (_507)
    {
        _514 = all(lessThanEqual(_70, vec2(1.0)));
    }
    else
    {
        _514 = _507;
    }
    return _514;
}

vec3 _76(inout vec2 _74, vec2 _75)
{
    vec2 _517 = _74;
    if (!_71(_517))
    {
        _74 = _75;
    }
    vec2 _524 = clamp(_74, vec2(0.0), vec2(1.0));
    vec3 _529 = texture(sceneTexture, _524).xyz;
    vec3 _542;
    if (_234.frostAmount <= 0.0)
    {
        _542 = _529;
    }
    else
    {
        _542 = mix(_529, texture(frostTexture, _524).xyz, vec3(min(_234.frostAmount, 1.0)));
    }
    return _542;
}

vec3 _92(vec2 _89, vec2 _90, vec2 _91)
{
    vec3 _662 = vec3(0.0);
    float _663 = 0.0;
    float _664 = 0.14285714924335479736328125;
    vec2 _666 = _90 * _234.dispersionStrength;
    for (int _672 = 1; _672 < 7; _672++)
    {
        float _680 = (float(_672) * _664) - 0.5;
        float _686 = 1.0 - abs(_680 * 2.0);
        vec2 _699 = _89 + (_666 * (_680 + 0.5));
        vec2 _700 = _91;
        vec3 _702 = _76(_699, _700);
        float _692 = _702.x;
        vec2 _710 = _89 + (_666 * _680);
        vec2 _711 = _91;
        vec3 _713 = _76(_710, _711);
        float _704 = _713.y;
        vec2 _722 = _89 + (_666 * (_680 - 0.5));
        vec2 _723 = _91;
        vec3 _725 = _76(_722, _723);
        float _715 = _725.z;
        _662 += (vec3(_692, _704, _715) * _686);
        _663 += _686;
    }
    return _662 / vec3(_663);
}

vec3 _106(vec2 _103, vec3 _104, float _105)
{
    vec3 _808 = (planeAxisX * _103.x) + (planeAxisZ * _103.y);
    vec3 _797 = _51(_808);
    mat3 _810 = mat3(vec3(viewToLens0), vec3(viewToLens1), vec3(viewToLens2));
    vec2 _833 = _103;
    vec3 _837 = transpose(_810) * _100(_833);
    vec3 _830 = _51(_837);
    vec2 _840 = _103;
    vec3 _844 = _830;
    vec3 _846 = _797;
    float _848 = _96(_840) - 1.0;
    vec3 _852 = _104;
    vec3 _854 = _86(_844, _846, _848) * _105;
    vec3 _839 = _66(_852, _854);
    vec3 _857 = _104;
    vec2 _856 = _61(_857);
    vec3 _864 = _104 + _839;
    vec2 _868 = _61(_864) - _856;
    vec2 _860 = _80(_868);
    vec2 _870 = _856 + _860;
    vec3 _878;
    if (_234.dispersionStrength < 0.001000000047497451305389404296875)
    {
        vec2 _881 = _870;
        vec2 _883 = _856;
        vec3 _885 = _76(_881, _883);
        _878 = _885;
    }
    else
    {
        vec2 _887 = _870;
        vec2 _889 = _860;
        vec2 _891 = _856;
        _878 = _92(_887, _889, _891);
    }
    return _878;
}

vec3 _111(vec2 _109, vec3 _110)
{
    vec2 _897 = _109;
    vec3 _899 = _110;
    float _901 = 1.0;
    return _106(_897, _899, _901);
}

void main()
{
    float _951 = length(localCoord);
    float _956 = _951;
    float _958 = 0.100000001490116119384765625;
    float _954 = _116(_956, _958);
    if (_954 <= 0.0)
    {
        discard;
    }
    float _965 = max(fwidth(_951), 9.9999997473787516355514526367188e-06);
    float _969 = max(lensRing.y, _965);
    float _979;
    if (lensRing.y > 9.9999997473787516355514526367188e-06)
    {
        _979 = min(lensRing.y / _969, 1.0);
    }
    else
    {
        _979 = 0.0;
    }
    float _975 = _979;
    float _989 = 1.0 - clamp(abs(_951 - lensRing.x) / _969, 0.0, 1.0);
    float _999 = _989 * _989;
    float _1003 = (_999 * _999) * _975;
    vec4 _1009 = _119();
    if (_234.passMode == 2)
    {
        float _1017 = (_1009.w * _1003) * _954;
        if (_1017 < 0.0030000000260770320892333984375)
        {
            discard;
        }
        fragColor = vec4(_1009.xyz, _1017);
        return;
    }
    vec2 _1042 = localCoord;
    vec3 _1044 = viewPoint;
    vec3 _1040 = _111(_1042, _1044);
    vec3 _1051;
    if (_234.passMode == 1)
    {
        _1051 = _1040;
    }
    else
    {
        _1051 = _1040 + (_1009.xyz * _1003);
    }
    vec3 _1047 = _1051;
    fragColor = vec4(_1047, _1009.w * _954);
}

