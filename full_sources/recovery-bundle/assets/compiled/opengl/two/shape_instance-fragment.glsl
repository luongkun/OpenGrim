#version 330

layout(std140) uniform FragmentCustomUniforms
{
    vec4 gradientStopColors[64];
    float gradientStopOffsets[64];
    vec2 screenSize;
} _1751;

uniform sampler2D TextureTable0;
uniform sampler2D TextureTable1;
uniform sampler2D TextureTable2;
uniform sampler2D TextureTable3;
uniform sampler2D TextureTable4;
uniform sampler2D TextureTable5;
uniform sampler2D TextureTable6;
uniform sampler2D TextureTable7;
uniform sampler2D TextureTable8;
uniform sampler2D TextureTable9;
uniform sampler2D TextureTable10;
uniform sampler2D TextureTable11;

flat in vec4 textureData;
flat in vec4 effectData;
flat in vec4 gradientBottomLeft;
flat in vec4 gradientTopLeft;
flat in vec4 gradientTopRight;
flat in vec4 gradientBottomRight;
flat in vec4 shapeColor;
flat in vec4 cornerRadii;
flat in uvec4 clipCorners;
flat in vec4 clipRect;
in vec2 canvasPosition;
flat in vec2 shapeSize;
flat in vec4 shapeStyle;
in vec2 fragCoord;
flat in vec4 liquidModulator;
in vec2 textureCoord;
layout(location = 0) out vec4 fragColor;
int _2230;
vec2 _2253;
vec2 _2257;
int _2361;
vec4 _2380;
vec2 _2766;
float _2775;
float _2778;
float _2791;
float _2819;
float _2857;
float _2904;
float _2906;
float _2926;
vec4 _2943;
mat3 _3089;
float _3118;

float _82(vec2 _80, vec4 _81)
{
    float _579;
    if (_80.x > 0.0)
    {
        float _585;
        if (_80.y > 0.0)
        {
            _585 = _81.x;
        }
        else
        {
            _585 = _81.y;
        }
        _579 = _585;
    }
    else
    {
        float _598;
        if (_80.y > 0.0)
        {
            _598 = _81.z;
        }
        else
        {
            _598 = _81.w;
        }
        _579 = _598;
    }
    return _579;
}

float _92(vec2 _89, vec2 _90, vec4 _91)
{
    vec4 _644 = clamp(_91, vec4(0.0), vec4(min(_90.x, _90.y)));
    vec2 _655 = _89;
    vec4 _657 = _644;
    float _654 = _82(_655, _657);
    vec2 _660 = (abs(_89) - _90) + vec2(_654);
    return (min(max(_660.x, _660.y), 0.0) + length(max(_660, vec2(0.0)))) - _654;
}

float _10(float _9)
{
    float _308 = max(fwidth(_9), 9.9999997473787516355514526367188e-06);
    return 1.0 - smoothstep((-0.5) * _308, 0.5 * _308, _9);
}

float _303()
{
    if (all(equal(clipCorners, uvec4(0u))))
    {
        return 1.0;
    }
    vec4 _3013 = vec4(clipCorners & uvec4(65535u)) / vec4(8.0);
    vec4 _3022 = vec4(clipCorners >> uvec4(16u)) / vec4(8.0);
    vec2 _3030 = clipRect.xy - _3022.xy;
    vec2 _3037 = ((clipRect.zw + _3022.xy) + _3022.zw) * 0.5;
    vec2 _3055 = (_3030 + _3037) - canvasPosition;
    vec2 _3056 = _3037;
    vec4 _3058 = _3013;
    float _3047 = _92(_3055, _3056, _3058);
    float _3061 = _3047;
    return _10(_3061);
}

float _107(float _106)
{
    float _780 = mod(_106, 6.283185482025146484375);
    float _785;
    if (_780 < 0.0)
    {
        _785 = _780 + 6.283185482025146484375;
    }
    else
    {
        _785 = _780;
    }
    return _785;
}

float _118(vec2 _112, float _113, float _114, float _115, float _116, bool _117)
{
    bool _795 = abs(_116) >= 6.283085346221923828125;
    float _800 = mod(_116, 6.283185482025146484375);
    if (_800 < 0.0)
    {
        _800 += 6.283185482025146484375;
    }
    if (_795)
    {
        _800 = 6.283185482025146484375;
    }
    float _812 = length(_112);
    if (_795)
    {
        return max(_113 - _812, _812 - _114);
    }
    float _832 = atan(_112.y, _112.x);
    float _834 = _115;
    float _826 = mod((_107(_832) - _107(_834)) + 6.283185482025146484375, 6.283185482025146484375);
    if (!_117)
    {
        float _844 = max(_113 - _812, _812 - _114);
        float _856;
        if (_826 <= _800)
        {
            _856 = (-min(_826, _800 - _826)) * _812;
        }
        else
        {
            _856 = min(_826 - _800, 6.283185482025146484375 - _826) * _812;
        }
        float _852 = _856;
        return max(_844, _852);
    }
    float _881 = (_113 + _114) * 0.5;
    float _886 = max((_114 - _113) * 0.5, 0.0);
    if (_886 <= 0.001000000047497451305389404296875)
    {
        float _897 = max(_113 - _812, _812 - _114);
        float _909;
        if (_826 <= _800)
        {
            _909 = (-min(_826, _800 - _826)) * _812;
        }
        else
        {
            _909 = min(_826 - _800, 6.283185482025146484375 - _826) * _812;
        }
        float _905 = _909;
        return max(_897, _905);
    }
    float _939;
    if (_826 <= _800)
    {
        _939 = _115 + _826;
    }
    else
    {
        float _944 = _826 - _800;
        float _948 = 6.283185482025146484375 - _826;
        float _954;
        if (_948 < _944)
        {
            _954 = _115;
        }
        else
        {
            _954 = _115 + _800;
        }
        _939 = _954;
    }
    vec2 _963 = vec2(cos(_939), sin(_939)) * _881;
    return length(_112 - _963) - _886;
}

float _126(vec2 _121, vec2 _122, vec4 _123, float _124, bool _125)
{
    float _979 = max(_124, 0.001000000047497451305389404296875);
    float _982 = max(0.0, min(_122.x, _122.y) - _979);
    float _991 = clamp(max(_123.x, _123.y), 0.0, _982);
    float _999 = max(max(_123.x, _123.y) - _991, 0.0);
    float _1008 = clamp(min(_123.x, _123.y) - _999, 0.0, _991);
    vec2 _1018 = _121;
    float _1020 = _1008;
    float _1022 = _991;
    float _1024 = _123.z;
    float _1027 = _123.w;
    bool _1030 = _125;
    return _118(_1018, _1020, _1022, _1024, _1027, _1030);
}

float _130(vec2 _128, vec2 _129)
{
    vec2 _1035 = max(_129, vec2(9.9999997473787516355514526367188e-06));
    float _1039 = length(_128 / _1035);
    float _1044 = length(_128 / (_1035 * _1035));
    if (_1044 <= 9.9999997473787516355514526367188e-06)
    {
        return -min(_1035.x, _1035.y);
    }
    return (_1039 * (_1039 - 1.0)) / _1044;
}

float _86(vec2 _84, vec4 _85)
{
    float _613;
    if (_84.x > 0.0)
    {
        float _619;
        if (_84.y > 0.0)
        {
            _619 = _85.x;
        }
        else
        {
            _619 = _85.y;
        }
        _613 = _619;
    }
    else
    {
        float _632;
        if (_84.y > 0.0)
        {
            _632 = _85.z;
        }
        else
        {
            _632 = _85.w;
        }
        _613 = _632;
    }
    return _613;
}

float _104(vec2 _100, vec2 _101, vec4 _102, vec4 _103)
{
    if (all(equal(_102, vec4(0.0))))
    {
        vec2 _720 = abs(_100) - _101;
        return max(_720.x, _720.y);
    }
    vec2 _732 = _100;
    vec4 _734 = _102;
    float _731 = _82(_732, _734);
    vec2 _737 = (abs(_100) - _101) + vec2(_731);
    vec2 _745 = max(_737, vec2(0.0));
    vec2 _749 = _100;
    vec4 _751 = _103;
    float _748 = max(_86(_749, _751), 1.0);
    float _755 = pow(pow(_745.x, _748) + pow(_745.y, _748), 1.0 / _748);
    return (min(max(_737.x, _737.y), 0.0) + _755) - _731;
}

float _139(vec2 _134, vec2 _135, vec4 _136, vec4 _137, int _138)
{
    if (_138 == 3)
    {
        vec2 _1075 = _134;
        vec2 _1077 = _135;
        return _130(_1075, _1077);
    }
    if (all(equal(_136, vec4(0.0))))
    {
        vec2 _1086 = abs(_134) - _135;
        return max(_1086.x, _1086.y);
    }
    if (_138 == 1)
    {
        vec2 _1102 = _134;
        vec2 _1104 = _135;
        vec4 _1106 = _136;
        vec4 _1108 = _137;
        return _104(_1102, _1104, _1106, _1108);
    }
    vec2 _1112 = _134;
    vec2 _1114 = _135;
    vec4 _1116 = _136;
    return _92(_1112, _1114, _1116);
}

float _268(vec2 _266, vec2 _267)
{
    if (_2361 == 4)
    {
        vec2 _2367 = _266;
        vec2 _2369 = _267;
        vec4 _2371 = vec4(0.0);
        float _2372 = 0.0;
        bool _2373 = false;
        return _126(_2367, _2369, _2371, _2372, _2373);
    }
    vec2 _2381 = -_266;
    vec2 _2382 = _267;
    vec4 _2384 = cornerRadii;
    vec4 _2386 = _2380;
    int _2388 = _2361;
    return _139(_2381, _2382, _2384, _2386, _2388);
}

float _280(float _279)
{
    return 2.0 * max(length(vec2(dFdx(_279), dFdy(_279))), 9.9999997473787516355514526367188e-06);
}

float _283(float _282)
{
    float _2569 = _282;
    float _2568 = _280(_2569);
    return 1.0 - smoothstep((-0.5) * _2568, 0.5 * _2568, _282);
}

vec2 _97(vec2 _95, vec2 _96)
{
    vec2 _682 = abs(_95) - _96;
    bvec2 _696 = bvec2(_682.x > _682.y);
    vec2 _687 = vec2(_696.x ? vec2(1.0, 0.0).x : vec2(0.0, 1.0).x, _696.y ? vec2(1.0, 0.0).y : vec2(0.0, 1.0).y);
    vec2 _698 = vec2((_95.x >= 0.0) ? 1.0 : (-1.0), (_95.y >= 0.0) ? 1.0 : (-1.0));
    return _687 * _698;
}

vec2 _264(vec2 _263)
{
    float _2342 = dot(_263, _263);
    vec2 _2349;
    if (_2342 > 1.0000000133514319600180897396058e-10)
    {
        _2349 = _263 / vec2(sqrt(_2342));
    }
    else
    {
        _2349 = vec2(0.0);
    }
    return _2349;
}

vec2 _272(vec2 _270, vec2 _271)
{
    if (_2361 == 1)
    {
        vec2 _2400 = -_270;
        vec4 _2401 = cornerRadii;
        float _2397 = _82(_2400, _2401);
        vec2 _2404 = (abs(_270) - _271) + vec2(_2397);
        vec2 _2412 = max(_2404, vec2(0.0));
        float _2415 = max(_2412.x, _2412.y);
        if ((_2397 == 0.0) || (_2415 <= 9.9999999747524270787835121154785e-07))
        {
            vec2 _2433 = _270;
            vec2 _2435 = _271 - vec2(_2397);
            return _97(_2433, _2435);
        }
        vec2 _2441 = -_270;
        vec4 _2442 = _2380;
        float _2438 = max(_86(_2441, _2442), 1.0);
        vec2 _2446 = pow(max(_2412 / vec2(_2415), vec2(9.9999999747524270787835121154785e-07)), vec2(_2438 - 1.0));
        _2446 *= vec2(float(_2412.x > 0.0), float(_2412.y > 0.0));
        vec2 _2468 = max(((-abs(_270)) - _271) + vec2(_2397), vec2(0.0));
        vec2 _2478 = pow(max(_2468 / vec2(_2415), vec2(9.9999999747524270787835121154785e-07)), vec2(_2438 - 1.0));
        _2478 *= vec2(float(_2468.x > 0.0), float(_2468.y > 0.0));
        vec2 _2505 = (_2446 - _2478) * sign(_270);
        return _264(_2505);
    }
    vec2 _2508 = vec2(0.5, 0.0);
    vec2 _2510 = vec2(0.0, 0.5);
    vec2 _2515 = _270 + _2508;
    vec2 _2516 = _271;
    vec2 _2522 = _270 - _2508;
    vec2 _2523 = _271;
    vec2 _2530 = _270 + _2510;
    vec2 _2531 = _271;
    vec2 _2537 = _270 - _2510;
    vec2 _2538 = _271;
    vec2 _2543 = vec2(_268(_2515, _2516) - _268(_2522, _2523), _268(_2530, _2531) - _268(_2537, _2538));
    return _264(_2543);
}

float _277(float _274, float _275, float _276)
{
    return clamp((_276 - _274) / max(9.9999997473787516355514526367188e-06, _275 - _274), 0.0, 1.0);
}

vec2 _258(vec2 _257)
{
    mat2 _2240 = mat2(vec2(gradientBottomLeft.xy), vec2(gradientBottomLeft.zw));
    return _2253 + (_2240 * (_257 - _2257));
}

vec4 _232(int _230, vec2 _231)
{
    if (_230 == 0)
    {
        return texture(TextureTable0, _231);
    }
    if (_230 == 1)
    {
        return texture(TextureTable1, _231);
    }
    if (_230 == 2)
    {
        return texture(TextureTable2, _231);
    }
    if (_230 == 3)
    {
        return texture(TextureTable3, _231);
    }
    if (_230 == 4)
    {
        return texture(TextureTable4, _231);
    }
    if (_230 == 5)
    {
        return texture(TextureTable5, _231);
    }
    if (_230 == 6)
    {
        return texture(TextureTable6, _231);
    }
    if (_230 == 7)
    {
        return texture(TextureTable7, _231);
    }
    if (_230 == 8)
    {
        return texture(TextureTable8, _231);
    }
    if (_230 == 9)
    {
        return texture(TextureTable9, _231);
    }
    if (_230 == 10)
    {
        return texture(TextureTable10, _231);
    }
    return texture(TextureTable11, _231);
}

vec4 _254(vec2 _253)
{
    int _2231 = _2230;
    vec2 _2233 = _253;
    return _232(_2231, _2233);
}

vec4 _290(vec2 _289)
{
    vec2 _2671 = _289;
    vec2 _2674 = _258(_2671);
    return _254(_2674);
}

vec4 _296(vec2 _293, vec2 _294, float _295)
{
    vec4 _2678 = vec4(0.0);
    float _2679 = 0.0;
    float _2680 = 0.14285714924335479736328125;
    for (int _2682 = 1; _2682 < 7; _2682++)
    {
        float _2690 = (float(_2682) * _2680) - 0.5;
        float _2696 = 1.0 - abs(_2690 * 2.0);
        vec2 _2710 = _293 + (_294 * ((_2690 + 0.5) * _295));
        vec4 _2701 = _290(_2710);
        vec2 _2720 = _293 + (_294 * (_2690 * _295));
        vec4 _2712 = _290(_2720);
        vec2 _2731 = _293 + (_294 * ((_2690 - 0.5) * _295));
        vec4 _2722 = _290(_2731);
        float _2733 = max(max(_2701.w, _2712.w), _2722.w);
        _2678 += (vec4(_2701.x, _2712.y, _2722.z, _2733) * _2696);
        _2679 += _2696;
    }
    return _2678 / vec4(_2679);
}

float _44(vec2 _42, mat3 _43)
{
    vec2 _445 = (_43 * vec3(_42, 1.0)).xy;
    return length(_445);
}

float _48(vec2 _46, mat3 _47)
{
    vec2 _457 = (_47 * vec3(_46, 1.0)).xy;
    return fract((atan(_457.y, _457.x) / 6.283185482025146484375) + 1.0);
}

float _52(vec2 _50, mat3 _51)
{
    vec2 _477 = abs((_51 * vec3(_50, 1.0)).xy);
    return _477.x + _477.y;
}

float _40(vec2 _38, mat3 _39)
{
    return (_39 * vec3(_38, 1.0)).x;
}

vec4 _227(float _224, int _225, int _226)
{
    float _1731 = clamp(_224, 0.0, 1.0);
    if (_226 <= 0)
    {
        return vec4(1.0);
    }
    bool _1741 = _226 == 1;
    bool _1757;
    if (!_1741)
    {
        _1757 = _1731 <= _1751.gradientStopOffsets[_225];
    }
    else
    {
        _1757 = _1741;
    }
    if (_1757)
    {
        return _1751.gradientStopColors[_225];
    }
    float _1807;
    for (int _1765 = 0; _1765 < 63; _1765++)
    {
        if (_1765 >= (_226 - 1))
        {
            break;
        }
        int _1781 = _225 + _1765;
        float _1785 = _1751.gradientStopOffsets[_1781];
        float _1789 = _1751.gradientStopOffsets[_1781 + 1];
        if ((_1731 >= _1785) && (_1731 <= _1789))
        {
            if (_1789 > _1785)
            {
                _1807 = (_1731 - _1785) / (_1789 - _1785);
            }
            else
            {
                _1807 = 0.0;
            }
            float _1803 = _1807;
            return mix(_1751.gradientStopColors[_1781], _1751.gradientStopColors[_1781 + 1], vec4(_1803));
        }
    }
    return _1751.gradientStopColors[(_225 + _226) - 1];
}

vec3 _16(vec3 _15)
{
    vec3 _325 = _15 / vec3(12.9200000762939453125);
    vec3 _330 = pow((_15 + vec3(0.054999999701976776123046875)) / vec3(1.05499994754791259765625), vec3(2.400000095367431640625));
    bvec3 _347 = lessThanEqual(_15, vec3(0.040449999272823333740234375));
    return vec3(_347.x ? _325.x : _330.x, _347.y ? _325.y : _330.y, _347.z ? _325.z : _330.z);
}

vec3 _22(vec3 _21)
{
    return mat3(vec3(1.224745273590087890625, -0.042057968676090240478515625, -0.01964226923882961273193359375), vec3(-0.22490437328815460205078125, 1.04208099842071533203125, -0.07865490019321441650390625), vec3(0.0, 0.0, 1.0985372066497802734375)) * _21;
}

vec3 _19(vec3 _18)
{
    vec3 _351 = _18 * 12.9200000762939453125;
    vec3 _354 = (pow(max(_18, vec3(0.0)), vec3(0.4166666567325592041015625)) * 1.05499994754791259765625) - vec3(0.054999999701976776123046875);
    bvec3 _370 = lessThanEqual(_18, vec3(0.003130800090730190277099609375));
    return vec3(_370.x ? _351.x : _354.x, _370.y ? _351.y : _354.y, _370.z ? _351.z : _354.z);
}

float _25()
{
    return fract(sin(dot(vec2(12.98980045318603515625, 78.233001708984375), gl_FragCoord.xy)) * 43758.546875);
}

vec4 _31(vec4 _30)
{
    float _403 = (_25() - 0.5) * 0.007842999882996082305908203125;
    vec4 _413;
    if (_30.w > 0.0)
    {
        _413 = vec4(clamp(_30.xyz + vec3(_403), vec3(0.0), vec3(1.0)), _30.w);
    }
    else
    {
        _413 = _30;
    }
    return _413;
}

vec4 _240(vec2 _235, int _236, int _237, int _238, mat3 _239)
{
    int _1955 = _238 % 8;
    int _1958 = _238 / 8;
    float _1965;
    if (_1955 == 2)
    {
        vec2 _1966 = _235;
        mat3 _1968 = _239;
        _1965 = _44(_1966, _1968);
    }
    else
    {
        if (_1955 == 3)
        {
            vec2 _1976 = _235;
            mat3 _1978 = _239;
            _1965 = _48(_1976, _1978);
        }
        else
        {
            if (_1955 == 4)
            {
                vec2 _1986 = _235;
                mat3 _1988 = _239;
                _1965 = _52(_1986, _1988);
            }
            else
            {
                vec2 _1992 = _235;
                mat3 _1994 = _239;
                _1965 = _40(_1992, _1994);
            }
        }
    }
    float _1998 = _1965;
    int _2000 = _236;
    int _2002 = _237;
    vec4 _1997 = _227(_1998, _2000, _2002);
    if (_1958 == 1)
    {
        vec3 _2009 = _1997.xyz;
        vec3 _2013 = _16(_2009);
        vec3 _2015 = _22(_2013);
        vec3 _2016 = _19(_2015);
        _1997.x = _2016.x;
        _1997.y = _2016.y;
        _1997.z = _2016.z;
    }
    vec4 _2023 = _1997;
    return _31(_2023);
}

vec4 _261(vec2 _260)
{
    if (textureData.y < 5.099999904632568359375)
    {
        return gradientBottomRight;
    }
    int _2273 = int((gradientBottomRight.x * 255.0) + 0.5);
    int _2279 = int((gradientBottomRight.y * 255.0) + 0.5);
    int _2285 = int((gradientBottomRight.z * 255.0) + 0.5);
    mat3 _2291 = mat3(vec3(vec3(shapeColor.xy, 0.0)), vec3(vec3(shapeColor.zw, 0.0)), vec3(vec3(textureData.zw, 1.0)));
    vec2 _2322 = _260;
    int _2324 = _2273;
    int _2326 = _2279;
    int _2328 = _2285;
    mat3 _2330 = _2291;
    vec4 _2321 = _240(_2322, _2324, _2326, _2328, _2330);
    _2321.w *= gradientBottomRight.w;
    return _2321;
}

float _287(float _285, float _286)
{
    float _2582 = _285;
    float _2581 = _280(_2582);
    vec2 _2585 = min(vec2(_285) + (vec2(-0.5, 0.5) * _2581), vec2(0.0));
    float _2593 = max(_286 * 0.800000011920928955078125, 9.9999997473787516355514526367188e-06);
    vec2 _2598 = clamp((_2585 + vec2(_286)) / vec2(_2593), vec2(0.0), vec2(1.0));
    vec2 _2609 = _2598 * _2598;
    float _2613 = (_2598.y - _2598.x) * (((_2609.x + (_2598.x * _2598.y)) + _2609.y) - ((0.5 * (_2598.x + _2598.y)) * (_2609.x + _2609.y)));
    float _2644 = max(_2585.y - max(_2585.x, (-_286) * 0.20000000298023223876953125), 0.0);
    return clamp(((_2593 * _2613) + _2644) / max(_2585.y - _2585.x, 9.9999997473787516355514526367188e-06), 0.0, 1.0);
}

vec4 _301(vec2 _299, float _300)
{
    vec2 _2765 = _2766;
    vec2 _2768 = _299 - _2766;
    vec4 _2772 = vec4(0.0);
    float _2773 = _2775;
    float _2777 = _2778;
    vec2 _2781 = _2768;
    vec2 _2783 = _2765;
    vec2 _2780 = _272(_2781, _2783);
    vec2 _2788 = _2768;
    vec2 _2786 = mix(_2780, _264(_2788), vec2(_2791));
    float _2802 = (-_2773) - _2777;
    float _2803 = -_2777;
    float _2804 = _300;
    float _2795 = _277(_2802, _2803, _2804);
    float _2807 = pow(_2795, 3.5) * _2773;
    float _2813 = 0.999000012874603271484375 * _2773;
    float _2817 = clamp(_2807 * _2819, -_2813, _2813);
    float _2826 = (_2819 * 0.20000000298023223876953125) * _2813;
    float _2840 = (-_2777) - 9.9999997473787516355514526367188e-05;
    float _2841 = (-_2777) * 0.300000011920928955078125;
    float _2842 = _300;
    float _2831 = _277(_2840, _2841, _2842);
    vec2 _2845 = (-_2786) * mix(_2817, _2826, _2831);
    vec2 _2853 = _299 + _2845;
    if (_2857 < 0.001000000047497451305389404296875)
    {
        vec2 _2862 = _2853;
        _2772 = _290(_2862);
    }
    else
    {
        vec2 _2866 = _2853;
        vec2 _2868 = _2845;
        float _2870 = _2857;
        _2772 = _296(_2866, _2868, _2870);
    }
    vec2 _2878 = _299 / (_2766 * 2.0);
    vec4 _2873 = _261(_2878);
    vec4 _2880 = _2772;
    vec4 _2882 = _2772;
    vec3 _2890 = mix(_2880.xyz, _2882.xyz * _2873.xyz, vec3(_2873.w));
    _2772.x = _2890.x;
    _2772.y = _2890.y;
    _2772.z = _2890.z;
    float _2898 = _300;
    float _2900 = _2777;
    float _2897 = _287(_2898, _2900);
    float _2903 = (_2904 - _2906) + 1.57079637050628662109375;
    vec2 _2911 = vec2(cos(_2903), sin(_2903));
    float _2917 = (smoothstep(0.3499999940395355224609375, 1.0, dot(_2780, -_2911)) * _2897) * _2926;
    float _2929 = ((smoothstep(0.3499999940395355224609375, 1.0, dot(_2780, _2911)) * _2897) * _2926) * 0.60000002384185791015625;
    vec4 _2950 = _2772;
    vec3 _2952 = _2950.xyz + ((_2943.xyz * (_2917 + _2929)) * _2943.w);
    _2772.x = _2952.x;
    _2772.y = _2952.y;
    _2772.z = _2952.z;
    float _2965 = -_2773;
    float _2966 = (-_2777) + 9.9999997473787516355514526367188e-05;
    float _2967 = _300;
    float _2959 = _277(_2965, _2966, _2967);
    float _2970 = _2959 * _2959;
    float _2974 = dot(_2786, _2911);
    vec4 _2991 = _2772;
    vec3 _2993 = _2991.xyz + ((_2943.xyz * (((_2974 * _2970) * 0.0500000007450580596923828125) * _2926)) * _2943.w);
    _2772.x = _2993.x;
    _2772.y = _2993.y;
    _2772.z = _2993.z;
    return _2772;
}

ivec2 _251(int _250)
{
    if (_250 == 0)
    {
        return textureSize(TextureTable0, 0);
    }
    if (_250 == 1)
    {
        return textureSize(TextureTable1, 0);
    }
    if (_250 == 2)
    {
        return textureSize(TextureTable2, 0);
    }
    if (_250 == 3)
    {
        return textureSize(TextureTable3, 0);
    }
    if (_250 == 4)
    {
        return textureSize(TextureTable4, 0);
    }
    if (_250 == 5)
    {
        return textureSize(TextureTable5, 0);
    }
    if (_250 == 6)
    {
        return textureSize(TextureTable6, 0);
    }
    if (_250 == 7)
    {
        return textureSize(TextureTable7, 0);
    }
    if (_250 == 8)
    {
        return textureSize(TextureTable8, 0);
    }
    if (_250 == 9)
    {
        return textureSize(TextureTable9, 0);
    }
    if (_250 == 10)
    {
        return textureSize(TextureTable10, 0);
    }
    return textureSize(TextureTable11, 0);
}

float _61(vec2 _58, ivec2 _59, float _60)
{
    vec2 _493 = fwidth(_58) * vec2(_59);
    return max(_60 * inversesqrt(max(dot(_493, _493), 9.9999999600419720025001879548654e-13)), 1.0);
}

float _66(vec4 _64, float _65)
{
    float _510 = max(min(_64.x, _64.y), min(max(_64.x, _64.y), _64.z));
    float _526 = smoothstep(2.0, 4.0, _65);
    return mix(_64.w, _510, _526);
}

vec4 _247(vec2 _246)
{
    vec2 _2127 = _246;
    int _2129 = int((gradientTopLeft.x * 255.0) + 0.5);
    int _2130 = int((gradientTopLeft.y * 255.0) + 0.5);
    int _2131 = int((gradientTopLeft.z * 255.0) + 0.5);
    mat3 _2132 = mat3(vec3(vec3(gradientTopRight.xy, 0.0)), vec3(vec3(gradientTopRight.zw, 0.0)), vec3(vec3(effectData.xy, 1.0)));
    return _240(_2127, _2129, _2130, _2131, _2132);
}

float _177(float _176)
{
    return max(0.0, 1.0 - abs(_176));
}

float _174(float _173)
{
    if (_173 < (-1.0))
    {
        return 0.0;
    }
    if (_173 < 0.0)
    {
        return (0.5 * (_173 + 1.0)) * (_173 + 1.0);
    }
    if (_173 < 1.0)
    {
        return 0.5 - ((0.5 * _173) * (_173 - 2.0));
    }
    return 1.0;
}

float _205(vec2 _203, vec2 _204)
{
    float _1550 = _203.y / max(_204.y, 9.9999997473787516355514526367188e-06);
    float _1557 = _204.x * sqrt(max(0.0, 1.0 - (_1550 * _1550)));
    float _1571 = _203.x + _1557;
    float _1577 = _203.x - _1557;
    return _174(_1571) - _174(_1577);
}

float _209(vec2 _207, vec2 _208)
{
    float _1582 = clamp(-1.0, _207.y - _208.y, _207.y + _208.y);
    float _1594 = clamp(1.0, _207.y - _208.y, _207.y + _208.y);
    if (_1582 == _1594)
    {
        return 0.0;
    }
    float _1612 = (_1594 - _1582) / 4.0;
    float _1617 = _1582 + (_1612 * 0.5);
    float _1622 = 0.0;
    float _1623 = 0.0;
    for (int _1624 = 0; _1624 < 4; _1624++)
    {
        float _1633 = _1617;
        float _1632 = _177(_1633);
        vec2 _1643 = vec2(_207.x, _207.y - _1617);
        vec2 _1644 = _208;
        _1622 += (_205(_1643, _1644) * _1632);
        _1623 += _1632;
        _1617 += _1612;
    }
    float _1660 = _1594;
    float _1663 = _1582;
    float _1659 = (_174(_1660) - _174(_1663)) / max(_1623, 9.9999997473787516355514526367188e-06);
    return _1622 * _1659;
}

float _185(float _180, float _181, float _182, float _183, float _184)
{
    float _1299 = min((_184 - _182) - abs(_181), 0.0);
    float _1307 = (_183 - _182) + sqrt(max(0.0, (_182 * _182) - (_1299 * _1299)));
    float _1324 = _180 + _1307;
    float _1329 = _180 - _1307;
    return _174(_1324) - _174(_1329);
}

float _191(vec2 _188, float _189, vec2 _190)
{
    float _1334 = _188.x;
    float _1337 = _188.y;
    float _1340 = _189;
    float _1342 = _190.x;
    float _1345 = _190.y;
    return _185(_1334, _1337, _1340, _1342, _1345);
}

float _196(vec2 _193, float _194, vec2 _195)
{
    float _1351 = _193.y;
    float _1354 = _193.x;
    float _1357 = _194;
    float _1359 = _195.y;
    float _1362 = _195.x;
    return _185(_1351, _1354, _1357, _1359, _1362);
}

float _201(vec2 _198, vec2 _199, float _200)
{
    float _1368 = 0.0;
    float _1369 = 0.0;
    float _1379;
    float _1391;
    if (abs(_198.x) > abs(_198.y))
    {
        _1379 = clamp(-1.0, _198.y - _199.y, _198.y + _199.y);
        _1391 = clamp(1.0, _198.y - _199.y, _198.y + _199.y);
        if (_1379 == _1391)
        {
            return 0.0;
        }
        float _1409 = (_1391 - _1379) / 4.0;
        float _1414 = _1379 + (_1409 * 0.5);
        for (int _1419 = 0; _1419 < 4; _1419++)
        {
            float _1430 = _1414;
            float _1429 = _177(_1430);
            vec2 _1440 = vec2(_198.x, _198.y - _1414);
            float _1441 = _200;
            vec2 _1443 = _199;
            _1369 += (_191(_1440, _1441, _1443) * _1429);
            _1368 += _1429;
            _1414 += _1409;
        }
    }
    else
    {
        _1379 = clamp(-1.0, _198.x - _199.x, _198.x + _199.x);
        _1391 = clamp(1.0, _198.x - _199.x, _198.x + _199.x);
        if (_1379 == _1391)
        {
            return 0.0;
        }
        float _1487 = (_1391 - _1379) / 4.0;
        float _1492 = _1379 + (_1487 * 0.5);
        for (int _1497 = 0; _1497 < 4; _1497++)
        {
            float _1506 = _1492;
            float _1505 = _177(_1506);
            vec2 _1516 = vec2(_198.x - _1492, _198.y);
            float _1517 = _200;
            vec2 _1519 = _199;
            _1369 += (_196(_1516, _1517, _1519) * _1505);
            _1368 += _1505;
            _1492 += _1487;
        }
    }
    float _1535 = _1391;
    float _1538 = _1379;
    float _1534 = (_174(_1535) - _174(_1538)) / max(_1368, 9.9999997473787516355514526367188e-06);
    return _1369 * _1534;
}

float _71(vec2 _69, vec2 _70)
{
    vec2 _538 = abs(_69) - _70;
    return length(max(_538, vec2(0.0))) + min(max(_538.x, _538.y), 0.0);
}

float _77(vec2 _74, vec2 _75, float _76)
{
    float _556 = clamp(_76, 0.0, min(_75.x, _75.y));
    vec2 _568 = _74;
    vec2 _570 = _75 - vec2(_556);
    return _71(_568, _570) - _556;
}

float _144(float _142, float _143)
{
    return max(_142, -(_142 + max(_143, 0.0)));
}

float _150(float _147, float _148, float _149)
{
    float _1130 = max(_149, 9.9999997473787516355514526367188e-06);
    return 1.0 - smoothstep(_148 - _1130, _148, _147);
}

float _159(float _153, vec4 _154, int _155, float _156, float _157, float _158)
{
    if (all(equal(_154, vec4(0.0))))
    {
        float _1147 = 1.0 - step(1.0, _153);
        if (_155 == 1)
        {
            float _1155 = smoothstep((1.0 - _156) - _158, 1.0 - _156, _153);
            return _1155 * _1147;
        }
        return _1147;
    }
    if (_155 == 1)
    {
        float _1174 = smoothstep(((1.0 - _156) - _158) - _157, (1.0 - _156) - _157, _153);
        float _1188 = _153;
        float _1190 = 1.0;
        float _1191 = _157;
        float _1187 = _150(_1188, _1190, _1191);
        return _1174 * _1187;
    }
    float _1198 = _153;
    float _1200 = 1.0;
    float _1201 = _157;
    return _150(_1198, _1200, _1201);
}

float _171(vec2 _162, vec2 _163, vec4 _164, vec4 _165, int _166, int _167, float _168, float _169, float _170)
{
    if (_166 == 3)
    {
        vec2 _1211 = _162;
        vec2 _1213 = _163;
        vec4 _1215 = _164;
        vec4 _1217 = _165;
        int _1219 = _166;
        float _1210 = _139(_1211, _1213, _1215, _1217, _1219);
        if (_167 == 1)
        {
            float _1226 = _1210;
            float _1228 = _168;
            _1210 = _144(_1226, _1228);
        }
        float _1231 = _1210;
        return _10(_1231);
    }
    vec2 _1239 = _162;
    vec2 _1241 = _163 - vec2(1.0);
    vec4 _1242 = _164;
    vec4 _1244 = _165;
    int _1246 = _166;
    float _1235 = _139(_1239, _1241, _1242, _1244, _1246);
    float _1249 = _1235;
    vec4 _1251 = _164;
    int _1253 = _167;
    float _1255 = _168;
    float _1257 = _169;
    float _1259 = _170;
    return _159(_1249, _1251, _1253, _1255, _1257, _1259);
}

vec4 _244(vec2 _243)
{
    vec2 _2072 = _243;
    int _2074 = int(textureData.x + 0.5);
    int _2075 = int(textureData.z + 0.5);
    int _2076 = int(effectData.z + 0.5);
    mat3 _2077 = mat3(vec3(vec3(gradientBottomLeft.xy, 0.0)), vec3(vec3(gradientBottomLeft.zw, 0.0)), vec3(vec3(effectData.xy, 1.0)));
    return _240(_2072, _2074, _2075, _2076, _2077);
}

vec3 _214(vec2 _212, vec2 _213)
{
    float _1675 = max(_213.y / 3.0, 9.9999997473787516355514526367188e-06);
    vec2 _1681 = floor((_212 * _213) / vec2(_1675));
    float _1689 = mod(_1681.x + _1681.y, 2.0);
    return mix(vec3(1.0), vec3(0.88235294818878173828125), vec3(_1689));
}

vec4 _221(vec2 _217, vec2 _218, vec4 _219, vec4 _220)
{
    vec2 _1705 = _217;
    vec2 _1707 = _218;
    vec3 _1704 = _214(_1705, _1707);
    vec3 _1710 = mix(_1704, _219.xyz, vec3(clamp(_219.w, 0.0, 1.0)));
    return vec4(_1710 * _220.xyz, _220.w);
}

vec4 _306()
{
    int _3066 = int(textureData.x + 0.5);
    bool _3074 = textureData.y > 4.5;
    bool _3081;
    if (_3074)
    {
        _3081 = textureData.y < 5.5;
    }
    else
    {
        _3081 = _3074;
    }
    if (_3081)
    {
        _2230 = _3066;
        _2766 = shapeSize * 0.5;
        _3089 = mat3(vec3(vec3(gradientBottomLeft.xy, 0.0)), vec3(vec3(gradientBottomLeft.zw, 0.0)), vec3(vec3(textureData.zw, 1.0)));
        _3118 = 1.0;
        _2906 = gradientTopRight.w;
        _2819 = effectData.x;
        _2775 = effectData.y;
        _2857 = effectData.z;
        _2791 = effectData.w;
        _2926 = gradientTopRight.x;
        _2904 = gradientTopRight.y;
        _2778 = gradientTopRight.z;
        _2380 = vec4(shapeStyle.x);
        _2361 = int(shapeStyle.z + 0.5);
        _2943 = gradientTopLeft;
        float _3144 = shapeStyle.w;
        vec2 _3147 = (fragCoord * (shapeSize + vec2(_3144 * 2.0))) - vec2(_3144);
        _2253 = vec2(canvasPosition.x / max(_1751.screenSize.x, 1.0), 1.0 - (canvasPosition.y / max(_1751.screenSize.y, 1.0)));
        _2257 = _3147;
        vec2 _3178 = _3147 - _2766;
        vec2 _3179 = _2766;
        float _3174 = _268(_3178, _3179);
        float _3183 = _3174;
        float _3182 = _283(_3183);
        vec2 _3187 = _3147;
        float _3189 = _3174;
        vec4 _3186 = _301(_3187, _3189);
        vec4 _3195 = _3186;
        vec3 _3197 = _3195.xyz * liquidModulator.xyz;
        _3186.x = _3197.x;
        _3186.y = _3197.y;
        _3186.z = _3197.z;
        _3186.w = (_3182 * shapeStyle.y) * liquidModulator.w;
        return _3186;
    }
    bool _3218 = textureData.y > 8.5;
    bool _3225;
    if (_3218)
    {
        _3225 = textureData.y < 9.5;
    }
    else
    {
        _3225 = _3218;
    }
    bool _3214 = _3225;
    bool _3228 = textureData.y > 0.5;
    bool _3235;
    if (_3228)
    {
        _3235 = textureData.y < 1.5;
    }
    else
    {
        _3235 = _3228;
    }
    if (_3235 || _3214)
    {
        int _3242 = _3066;
        vec2 _3245 = textureCoord;
        ivec2 _3247 = _251(_3242);
        float _3248 = textureData.z;
        float _3240 = _61(_3245, _3247, _3248);
        int _3253 = _3066;
        vec2 _3255 = textureCoord;
        vec4 _3258 = _232(_3253, _3255);
        float _3259 = _3240;
        float _3252 = _66(_3258, _3259) - 0.449999988079071044921875;
        float _3264 = smoothstep(-0.5, 0.5, _3252 * _3240);
        vec3 _3271;
        if (_3214)
        {
            _3271 = cornerRadii.xyz;
        }
        else
        {
            _3271 = effectData.xyz;
        }
        vec3 _3269 = _3271;
        if (_3269.x > 0.5)
        {
            _3264 *= (1.0 - smoothstep(_3269.y, _3269.z, canvasPosition.x));
        }
        vec4 _3297;
        if (_3214)
        {
            vec2 _3301 = fragCoord;
            _3297 = shapeColor * _247(_3301);
        }
        else
        {
            _3297 = shapeColor;
        }
        vec4 _3295 = _3297;
        return vec4(_3295.xyz, _3295.w * _3264);
    }
    bool _3321 = textureData.y > 3.5;
    bool _3327;
    if (_3321)
    {
        _3327 = textureData.y < 4.5;
    }
    else
    {
        _3327 = _3321;
    }
    if (_3327)
    {
        float _3330 = max(textureData.z, 0.001000000047497451305389404296875);
        vec2 _3334 = ((fragCoord - vec2(0.5)) * shapeSize) / vec2(_3330);
        vec2 _3343 = cornerRadii.xy;
        float _3346 = cornerRadii.z;
        int _3349 = int(shapeStyle.z + 0.5);
        float _3362;
        if (_3349 == 3)
        {
            vec2 _3358 = max(_3343 - vec2(1.0), vec2(9.9999997473787516355514526367188e-06));
            float _3368;
            if (length(_3334 / _3358) < 1.0)
            {
                _3368 = 1.0;
            }
            else
            {
                vec2 _3372 = _3334;
                vec2 _3374 = _3343;
                _3368 = _209(_3372, _3374);
            }
            _3362 = _3368;
        }
        else
        {
            vec2 _3379 = _3343 - vec2(_3346 + 1.0);
            float _3390;
            if (all(lessThan(abs(_3334), _3379)))
            {
                _3390 = 1.0;
            }
            else
            {
                vec2 _3394 = _3334;
                vec2 _3396 = _3343;
                float _3398 = _3346;
                _3390 = _201(_3394, _3396, _3398);
            }
            _3362 = _3390;
        }
        vec2 _3402 = _3334 + effectData.zw;
        float _3410;
        if (_3349 == 3)
        {
            vec2 _3413 = _3402;
            vec2 _3415 = effectData.xy;
            _3410 = _130(_3413, _3415);
        }
        else
        {
            vec2 _3420 = _3402;
            vec2 _3422 = effectData.xy;
            float _3425 = cornerRadii.w;
            _3410 = _77(_3420, _3422, _3425);
        }
        float _3407 = _3410;
        if (shapeStyle.w < 0.5)
        {
            float _3435 = _3407;
            _3362 *= (1.0 - _10(_3435));
        }
        vec4 _3441 = shapeColor;
        _3441.w *= _3362;
        vec4 _3448 = _3441;
        return _31(_3448);
    }
    vec2 _3452 = shapeSize * 0.5;
    vec2 _3455 = _3452 - (fragCoord * shapeSize);
    int _3461 = int(shapeStyle.z + 0.5);
    vec2 _3474 = _3455;
    vec2 _3476 = _3452;
    vec4 _3478 = cornerRadii;
    vec4 _3480 = vec4(shapeStyle.x);
    int _3481 = _3461;
    int _3483 = int(shapeStyle.w > 0.5);
    float _3484 = shapeStyle.y;
    float _3487 = textureData.w;
    float _3490 = effectData.w;
    float _3466 = _171(_3474, _3476, _3478, _3480, _3481, _3483, _3484, _3487, _3490);
    vec4 _3494 = shapeColor;
    bool _3499 = textureData.y > 2.5;
    bool _3505;
    if (_3499)
    {
        _3505 = textureData.y < 3.5;
    }
    else
    {
        _3505 = _3499;
    }
    if (_3505)
    {
        vec2 _3508 = vec2(canvasPosition.x / max(effectData.x, 1.0), 1.0 - (canvasPosition.y / max(effectData.y, 1.0)));
        int _3523 = _3066;
        vec2 _3525 = _3508;
        vec4 _3529 = _3494;
        vec3 _3531 = _3529.xyz * _232(_3523, _3525).xyz;
        _3494.x = _3531.x;
        _3494.y = _3531.y;
        _3494.z = _3531.z;
    }
    else
    {
        bool _3541 = textureData.y > 5.5;
        bool _3548;
        if (_3541)
        {
            _3548 = textureData.y < 6.5;
        }
        else
        {
            _3548 = _3541;
        }
        bool _3562;
        if (!_3548)
        {
            bool _3555 = textureData.y > 7.5;
            bool _3561;
            if (_3555)
            {
                _3561 = textureData.y < 8.5;
            }
            else
            {
                _3561 = _3555;
            }
            _3562 = _3561;
        }
        else
        {
            _3562 = _3548;
        }
        if (_3562)
        {
            vec2 _3566 = fragCoord;
            vec4 _3565 = _244(_3566);
            vec4 _3572;
            if (textureData.y > 7.5)
            {
                vec2 _3575 = fragCoord;
                vec2 _3577 = shapeSize;
                vec4 _3579 = _3565;
                vec4 _3581 = shapeColor;
                _3572 = _221(_3575, _3577, _3579, _3581);
            }
            else
            {
                _3572 = _3494 * _3565;
            }
            _3494 = _3572;
        }
        else
        {
            bool _3592 = textureData.y > 1.5;
            bool _3598;
            if (_3592)
            {
                _3598 = textureData.y < 2.5;
            }
            else
            {
                _3598 = _3592;
            }
            bool _3611;
            if (!_3598)
            {
                bool _3604 = textureData.y > 6.5;
                bool _3610;
                if (_3604)
                {
                    _3610 = textureData.y < 7.5;
                }
                else
                {
                    _3610 = _3604;
                }
                _3611 = _3610;
            }
            else
            {
                _3611 = _3598;
            }
            if (_3611)
            {
                vec4 _3614 = mix(gradientTopLeft, gradientBottomLeft, vec4(fragCoord.y));
                vec4 _3621 = mix(gradientTopRight, gradientBottomRight, vec4(fragCoord.y));
                vec4 _3628 = mix(_3614, _3621, vec4(fragCoord.x));
                if (effectData.z > 0.5)
                {
                    vec3 _3640 = _3628.xyz;
                    vec3 _3644 = _16(_3640);
                    vec3 _3646 = _22(_3644);
                    vec3 _3647 = _19(_3646);
                    _3628.x = _3647.x;
                    _3628.y = _3647.y;
                    _3628.z = _3647.z;
                    vec4 _3654 = _3628;
                    _3628 = _31(_3654);
                }
                vec4 _3660;
                if (textureData.y > 6.5)
                {
                    vec2 _3663 = fragCoord;
                    vec2 _3665 = shapeSize;
                    vec4 _3667 = _3628;
                    vec4 _3669 = shapeColor;
                    _3660 = _221(_3663, _3665, _3667, _3669);
                }
                else
                {
                    _3660 = _3494 * _3628;
                }
                _3494 = _3660;
            }
            else
            {
                if (textureData.x >= 0.0)
                {
                    int _3683 = _3066;
                    vec2 _3685 = textureCoord;
                    _3494 *= _232(_3683, _3685);
                }
            }
        }
    }
    _3494.w *= _3466;
    return _3494;
}

void main()
{
    bool _3700 = clipRect.z >= 0.0;
    bool _3741;
    if (_3700)
    {
        bool _3707 = canvasPosition.x < clipRect.x;
        bool _3716;
        if (!_3707)
        {
            _3716 = canvasPosition.y < clipRect.y;
        }
        else
        {
            _3716 = _3707;
        }
        bool _3728;
        if (!_3716)
        {
            _3728 = canvasPosition.x >= (clipRect.x + clipRect.z);
        }
        else
        {
            _3728 = _3716;
        }
        bool _3740;
        if (!_3728)
        {
            _3740 = canvasPosition.y >= (clipRect.y + clipRect.w);
        }
        else
        {
            _3740 = _3728;
        }
        _3741 = _3740;
    }
    else
    {
        _3741 = _3700;
    }
    if (_3741)
    {
        discard;
    }
    float _3745 = _303();
    if (_3745 <= 0.0)
    {
        discard;
    }
    vec4 _3753 = _306();
    vec4 _3752 = _3753;
    _3752.w *= _3745;
    fragColor = _3752;
}

