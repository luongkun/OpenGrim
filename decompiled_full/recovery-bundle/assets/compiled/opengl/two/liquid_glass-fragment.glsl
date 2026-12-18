#version 330

layout(std140) uniform FragmentCustomUniforms
{
    vec2 localCenter;
    mat3 localToTextureTransform;
    mat3 textureToLocalTransform;
    float tileExpansionScale;
    float layerRotation;
    float refractionStrength;
    float refractionRadius;
    float dispersionStrength;
    float radialSplay;
    float lightIntensity;
    float lightAngle;
    float bevelSize;
    vec4 cornerRadii;
    vec4 cornerSmoothings;
    int glassShapeType;
    vec4 glassArcParameters;
    float glassArcSmoothness;
    int glassArcRoundedCaps;
    int renderMode;
    vec4 colorModulator;
    vec4 lightColor;
    int tintType;
    vec4 tintColor;
    float tintOpacity;
    int tintStopCount;
    vec4 gradientStopColors[64];
    float gradientStopOffsets[64];
    mat3 tintTransform;
} _788;

uniform sampler2D sceneTexture;

in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

float _61(float _60)
{
    float _424 = mod(_60, 6.283185482025146484375);
    float _429;
    if (_424 < 0.0)
    {
        _429 = _424 + 6.283185482025146484375;
    }
    else
    {
        _429 = _424;
    }
    return _429;
}

float _72(vec2 _66, float _67, float _68, float _69, float _70, bool _71)
{
    bool _439 = abs(_70) >= 6.283085346221923828125;
    float _444 = mod(_70, 6.283185482025146484375);
    if (_444 < 0.0)
    {
        _444 += 6.283185482025146484375;
    }
    if (_439)
    {
        _444 = 6.283185482025146484375;
    }
    float _456 = length(_66);
    if (_439)
    {
        return max(_67 - _456, _456 - _68);
    }
    float _476 = atan(_66.y, _66.x);
    float _478 = _69;
    float _470 = mod((_61(_476) - _61(_478)) + 6.283185482025146484375, 6.283185482025146484375);
    if (!_71)
    {
        float _488 = max(_67 - _456, _456 - _68);
        float _500;
        if (_470 <= _444)
        {
            _500 = (-min(_470, _444 - _470)) * _456;
        }
        else
        {
            _500 = min(_470 - _444, 6.283185482025146484375 - _470) * _456;
        }
        float _496 = _500;
        return max(_488, _496);
    }
    float _525 = (_67 + _68) * 0.5;
    float _531 = max((_68 - _67) * 0.5, 0.0);
    if (_531 <= 0.001000000047497451305389404296875)
    {
        float _542 = max(_67 - _456, _456 - _68);
        float _554;
        if (_470 <= _444)
        {
            _554 = (-min(_470, _444 - _470)) * _456;
        }
        else
        {
            _554 = min(_470 - _444, 6.283185482025146484375 - _470) * _456;
        }
        float _550 = _554;
        return max(_542, _550);
    }
    float _584;
    if (_470 <= _444)
    {
        _584 = _69 + _470;
    }
    else
    {
        float _589 = _470 - _444;
        float _593 = 6.283185482025146484375 - _470;
        float _599;
        if (_593 < _589)
        {
            _599 = _69;
        }
        else
        {
            _599 = _69 + _444;
        }
        _584 = _599;
    }
    vec2 _608 = vec2(cos(_584), sin(_584)) * _525;
    return length(_66 - _608) - _531;
}

float _80(vec2 _75, vec2 _76, vec4 _77, float _78, bool _79)
{
    float _624 = max(_78, 0.001000000047497451305389404296875);
    float _627 = max(0.0, min(_76.x, _76.y) - _624);
    float _636 = clamp(max(_77.x, _77.y), 0.0, _627);
    float _644 = max(max(_77.x, _77.y) - _636, 0.0);
    float _653 = clamp(min(_77.x, _77.y) - _644, 0.0, _636);
    vec2 _663 = _75;
    float _665 = _653;
    float _667 = _636;
    float _669 = _77.z;
    float _672 = _77.w;
    bool _675 = _79;
    return _72(_663, _665, _667, _669, _672, _675);
}

float _85(vec2 _83, vec2 _84)
{
    vec2 _680 = max(_84, vec2(9.9999997473787516355514526367188e-06));
    float _685 = length(_83 / _680);
    float _690 = length(_83 / (_680 * _680));
    if (_690 <= 9.9999997473787516355514526367188e-06)
    {
        return -min(_680.x, _680.y);
    }
    return (_685 * (_685 - 1.0)) / _690;
}

float _34(vec2 _32, vec4 _33)
{
    float _220;
    if (_32.x > 0.0)
    {
        float _226;
        if (_32.y > 0.0)
        {
            _226 = _33.x;
        }
        else
        {
            _226 = _33.y;
        }
        _220 = _226;
    }
    else
    {
        float _239;
        if (_32.y > 0.0)
        {
            _239 = _33.z;
        }
        else
        {
            _239 = _33.w;
        }
        _220 = _239;
    }
    return _220;
}

float _38(vec2 _36, vec4 _37)
{
    float _256;
    if (_36.x > 0.0)
    {
        float _262;
        if (_36.y > 0.0)
        {
            _262 = _37.x;
        }
        else
        {
            _262 = _37.y;
        }
        _256 = _262;
    }
    else
    {
        float _275;
        if (_36.y > 0.0)
        {
            _275 = _37.z;
        }
        else
        {
            _275 = _37.w;
        }
        _256 = _275;
    }
    return _256;
}

float _56(vec2 _52, vec2 _53, vec4 _54, vec4 _55)
{
    if (all(equal(_54, vec4(0.0))))
    {
        vec2 _364 = abs(_52) - _53;
        return max(_364.x, _364.y);
    }
    vec2 _376 = _52;
    vec4 _378 = _54;
    float _375 = _34(_376, _378);
    vec2 _381 = (abs(_52) - _53) + vec2(_375);
    vec2 _389 = max(_381, vec2(0.0));
    vec2 _393 = _52;
    vec4 _395 = _55;
    float _392 = max(_38(_393, _395), 1.0);
    float _399 = pow(pow(_389.x, _392) + pow(_389.y, _392), 1.0 / _392);
    return (min(max(_381.x, _381.y), 0.0) + _399) - _375;
}

float _44(vec2 _41, vec2 _42, vec4 _43)
{
    vec4 _287 = clamp(_43, vec4(0.0), vec4(min(_42.x, _42.y)));
    vec2 _298 = _41;
    vec4 _300 = _287;
    float _297 = _34(_298, _300);
    vec2 _303 = (abs(_41) - _42) + vec2(_297);
    return (min(max(_303.x, _303.y), 0.0) + length(max(_303, vec2(0.0)))) - _297;
}

float _95(vec2 _90, vec2 _91, vec4 _92, vec4 _93, int _94)
{
    if (_94 == 3)
    {
        vec2 _721 = _90;
        vec2 _723 = _91;
        return _85(_721, _723);
    }
    if (all(equal(_92, vec4(0.0))))
    {
        vec2 _732 = abs(_90) - _91;
        return max(_732.x, _732.y);
    }
    if (_94 == 1)
    {
        vec2 _748 = _90;
        vec2 _750 = _91;
        vec4 _752 = _92;
        vec4 _754 = _93;
        return _56(_748, _750, _752, _754);
    }
    vec2 _758 = _90;
    vec2 _760 = _91;
    vec4 _762 = _92;
    return _44(_758, _760, _762);
}

float _119(vec2 _117, vec2 _118)
{
    if (_788.glassShapeType == 4)
    {
        vec2 _1025 = _117;
        vec2 _1027 = _118;
        vec4 _1029 = _788.glassArcParameters;
        float _1032 = _788.glassArcSmoothness;
        bool _1035 = _788.glassArcRoundedCaps == 1;
        return _80(_1025, _1027, _1029, _1032, _1035);
    }
    vec2 _1042 = -_117;
    vec2 _1043 = _118;
    vec4 _1045 = _788.cornerRadii;
    vec4 _1048 = _788.cornerSmoothings;
    int _1051 = _788.glassShapeType;
    return _95(_1042, _1043, _1045, _1048, _1051);
}

float _132(float _131)
{
    return 2.0 * max(length(vec2(dFdx(_131), dFdy(_131))), 9.9999997473787516355514526367188e-06);
}

float _135(float _134)
{
    float _1237 = _134;
    float _1236 = _132(_1237);
    return 1.0 - smoothstep((-0.5) * _1236, 0.5 * _1236, _134);
}

vec2 _49(vec2 _47, vec2 _48)
{
    vec2 _326 = abs(_47) - _48;
    bvec2 _340 = bvec2(_326.x > _326.y);
    vec2 _331 = vec2(_340.x ? vec2(1.0, 0.0).x : vec2(0.0, 1.0).x, _340.y ? vec2(1.0, 0.0).y : vec2(0.0, 1.0).y);
    vec2 _342 = vec2((_47.x >= 0.0) ? 1.0 : (-1.0), (_47.y >= 0.0) ? 1.0 : (-1.0));
    return _331 * _342;
}

vec2 _115(vec2 _114)
{
    float _994 = dot(_114, _114);
    vec2 _1001;
    if (_994 > 1.0000000133514319600180897396058e-10)
    {
        _1001 = _114 / vec2(sqrt(_994));
    }
    else
    {
        _1001 = vec2(0.0);
    }
    return _1001;
}

vec2 _123(vec2 _121, vec2 _122)
{
    if (_788.glassShapeType == 1)
    {
        vec2 _1065 = -_121;
        vec4 _1066 = _788.cornerRadii;
        float _1062 = _34(_1065, _1066);
        vec2 _1070 = (abs(_121) - _122) + vec2(_1062);
        vec2 _1078 = max(_1070, vec2(0.0));
        float _1081 = max(_1078.x, _1078.y);
        if ((_1062 == 0.0) || (_1081 <= 9.9999999747524270787835121154785e-07))
        {
            vec2 _1099 = _121;
            vec2 _1101 = _122 - vec2(_1062);
            return _49(_1099, _1101);
        }
        vec2 _1107 = -_121;
        vec4 _1108 = _788.cornerSmoothings;
        float _1104 = max(_38(_1107, _1108), 1.0);
        vec2 _1113 = pow(max(_1078 / vec2(_1081), vec2(9.9999999747524270787835121154785e-07)), vec2(_1104 - 1.0));
        _1113 *= vec2(float(_1078.x > 0.0), float(_1078.y > 0.0));
        vec2 _1135 = max(((-abs(_121)) - _122) + vec2(_1062), vec2(0.0));
        vec2 _1145 = pow(max(_1135 / vec2(_1081), vec2(9.9999999747524270787835121154785e-07)), vec2(_1104 - 1.0));
        _1145 *= vec2(float(_1135.x > 0.0), float(_1135.y > 0.0));
        vec2 _1172 = (_1113 - _1145) * sign(_121);
        return _115(_1172);
    }
    vec2 _1175 = vec2(0.5, 0.0);
    vec2 _1177 = vec2(0.0, 0.5);
    vec2 _1182 = _121 + _1175;
    vec2 _1183 = _122;
    vec2 _1189 = _121 - _1175;
    vec2 _1190 = _122;
    vec2 _1197 = _121 + _1177;
    vec2 _1198 = _122;
    vec2 _1204 = _121 - _1177;
    vec2 _1205 = _122;
    vec2 _1210 = vec2(_119(_1182, _1183) - _119(_1189, _1190), _119(_1197, _1198) - _119(_1204, _1205));
    return _115(_1210);
}

float _129(float _126, float _127, float _128)
{
    return clamp((_128 - _126) / max(9.9999997473787516355514526367188e-06, _127 - _126), 0.0, 1.0);
}

vec2 _109(vec2 _108)
{
    vec2 _888 = (_788.localToTextureTransform * vec3(_108, 1.0)).xy;
    return ((_888 - vec2(0.5)) * _788.tileExpansionScale) + vec2(0.5);
}

vec4 _105(vec2 _104)
{
    return texture(sceneTexture, _104);
}

vec4 _143(vec2 _142)
{
    vec2 _1340 = _142;
    vec2 _1343 = _109(_1340);
    return _105(_1343);
}

vec4 _149(vec2 _146, vec2 _147, float _148)
{
    vec4 _1347 = vec4(0.0);
    float _1348 = 0.0;
    float _1349 = 0.14285714924335479736328125;
    for (int _1351 = 1; _1351 < 7; _1351++)
    {
        float _1360 = (float(_1351) * _1349) - 0.5;
        float _1366 = 1.0 - abs(_1360 * 2.0);
        vec2 _1380 = _146 + (_147 * ((_1360 + 0.5) * _148));
        vec4 _1371 = _143(_1380);
        vec2 _1390 = _146 + (_147 * (_1360 * _148));
        vec4 _1382 = _143(_1390);
        vec2 _1401 = _146 + (_147 * ((_1360 - 0.5) * _148));
        vec4 _1392 = _143(_1401);
        float _1403 = max(max(_1371.w, _1382.w), _1392.w);
        _1347 += (vec4(_1371.x, _1382.y, _1392.z, _1403) * _1366);
        _1348 += _1366;
    }
    return _1347 / vec4(_1348);
}

float _19(vec2 _17, mat3 _18)
{
    vec2 _168 = (_18 * vec3(_17, 1.0)).xy;
    return length(_168);
}

float _23(vec2 _21, mat3 _22)
{
    vec2 _180 = (_22 * vec3(_21, 1.0)).xy;
    return fract((atan(_180.y, _180.x) / 6.283185482025146484375) + 1.0);
}

float _27(vec2 _25, mat3 _26)
{
    vec2 _200 = abs((_26 * vec3(_25, 1.0)).xy);
    return _200.x + _200.y;
}

float _15(vec2 _13, mat3 _14)
{
    return (_14 * vec3(_13, 1.0)).x;
}

vec4 _101(float _98, int _99, int _100)
{
    float _767 = clamp(_98, 0.0, 1.0);
    if (_100 <= 0)
    {
        return vec4(1.0);
    }
    bool _778 = _100 == 1;
    bool _795;
    if (!_778)
    {
        _795 = _767 <= _788.gradientStopOffsets[_99];
    }
    else
    {
        _795 = _778;
    }
    if (_795)
    {
        return _788.gradientStopColors[_99];
    }
    float _846;
    for (int _804 = 0; _804 < 63; _804++)
    {
        if (_804 >= (_100 - 1))
        {
            break;
        }
        int _820 = _99 + _804;
        float _824 = _788.gradientStopOffsets[_820];
        float _828 = _788.gradientStopOffsets[_820 + 1];
        if ((_767 >= _824) && (_767 <= _828))
        {
            if (_828 > _824)
            {
                _846 = (_767 - _824) / (_828 - _824);
            }
            else
            {
                _846 = 0.0;
            }
            float _842 = _846;
            return mix(_788.gradientStopColors[_820], _788.gradientStopColors[_820 + 1], vec4(_842));
        }
    }
    return _788.gradientStopColors[(_99 + _100) - 1];
}

vec4 _112(vec2 _111)
{
    if (_788.tintType == 0)
    {
        return vec4(_788.tintColor.xyz, _788.tintColor.w * _788.tintOpacity);
    }
    float _936;
    if (_788.tintType == 2)
    {
        vec2 _938 = _111;
        mat3 _940 = _788.tintTransform;
        _936 = _19(_938, _940);
    }
    else
    {
        if (_788.tintType == 3)
        {
            vec2 _950 = _111;
            mat3 _952 = _788.tintTransform;
            _936 = _23(_950, _952);
        }
        else
        {
            if (_788.tintType == 4)
            {
                vec2 _963 = _111;
                mat3 _965 = _788.tintTransform;
                _936 = _27(_963, _965);
            }
            else
            {
                vec2 _970 = _111;
                mat3 _972 = _788.tintTransform;
                _936 = _15(_970, _972);
            }
        }
    }
    float _978 = _936;
    int _980 = 0;
    int _981 = _788.tintStopCount;
    vec4 _976 = _101(_978, _980, _981);
    _976.w *= _788.tintOpacity;
    return _976;
}

float _140(float _138, float _139)
{
    float _1251 = _138;
    float _1250 = _132(_1251);
    vec2 _1254 = min(vec2(_138) + (vec2(-0.5, 0.5) * _1250), vec2(0.0));
    float _1262 = max(_139 * 0.800000011920928955078125, 9.9999997473787516355514526367188e-06);
    vec2 _1267 = clamp((_1254 + vec2(_139)) / vec2(_1262), vec2(0.0), vec2(1.0));
    vec2 _1278 = _1267 * _1267;
    float _1282 = (_1267.y - _1267.x) * (((_1278.x + (_1267.x * _1267.y)) + _1278.y) - ((0.5 * (_1267.x + _1267.y)) * (_1278.x + _1278.y)));
    float _1313 = max(_1254.y - max(_1254.x, (-_139) * 0.20000000298023223876953125), 0.0);
    return clamp(((_1262 * _1282) + _1313) / max(_1254.y - _1254.x, 9.9999997473787516355514526367188e-06), 0.0, 1.0);
}

vec4 _154(vec2 _152, float _153)
{
    vec2 _1435 = _788.localCenter;
    vec2 _1439 = _152 - _788.localCenter;
    vec4 _1444 = vec4(0.0);
    float _1445 = _788.refractionRadius;
    float _1449 = _788.bevelSize;
    vec2 _1454 = _1439;
    vec2 _1456 = _1435;
    vec2 _1453 = _123(_1454, _1456);
    vec2 _1461 = _1439;
    vec2 _1459 = mix(_1453, _115(_1461), vec2(_788.radialSplay));
    float _1476 = (-_1445) - _1449;
    float _1477 = -_1449;
    float _1478 = _153;
    float _1469 = _129(_1476, _1477, _1478);
    float _1481 = pow(_1469, 3.5) * _1445;
    float _1487 = 0.999000012874603271484375 * _1445;
    float _1491 = clamp(_1481 * _788.refractionStrength, -_1487, _1487);
    float _1501 = (_788.refractionStrength * 0.20000000298023223876953125) * _1487;
    float _1516 = (-_1449) - 9.9999997473787516355514526367188e-05;
    float _1517 = (-_1449) * 0.300000011920928955078125;
    float _1518 = _153;
    float _1507 = _129(_1516, _1517, _1518);
    vec2 _1521 = (-_1459) * mix(_1491, _1501, _1507);
    vec2 _1529 = _152 + _1521;
    if (_788.dispersionStrength < 0.001000000047497451305389404296875)
    {
        vec2 _1538 = _1529;
        _1444 = _143(_1538);
    }
    else
    {
        vec2 _1542 = _1529;
        vec2 _1544 = _1521;
        float _1546 = _788.dispersionStrength;
        _1444 = _149(_1542, _1544, _1546);
    }
    vec2 _1556 = _152 / (_788.localCenter * 2.0);
    vec4 _1550 = _112(_1556);
    vec4 _1558 = _1444;
    vec4 _1560 = _1444;
    vec3 _1568 = mix(_1558.xyz, _1560.xyz * _1550.xyz, vec3(_1550.w));
    _1444.x = _1568.x;
    _1444.y = _1568.y;
    _1444.z = _1568.z;
    float _1576 = _153;
    float _1578 = _1449;
    float _1575 = _140(_1576, _1578);
    float _1581 = (_788.lightAngle - _788.layerRotation) + 1.57079637050628662109375;
    vec2 _1590 = vec2(cos(_1581), sin(_1581));
    float _1596 = (smoothstep(0.3499999940395355224609375, 1.0, dot(_1453, -_1590)) * _1575) * _788.lightIntensity;
    float _1609 = ((smoothstep(0.3499999940395355224609375, 1.0, dot(_1453, _1590)) * _1575) * _788.lightIntensity) * 0.60000002384185791015625;
    vec4 _1632 = _1444;
    vec3 _1634 = _1632.xyz + ((_788.lightColor.xyz * (_1596 + _1609)) * _788.lightColor.w);
    _1444.x = _1634.x;
    _1444.y = _1634.y;
    _1444.z = _1634.z;
    float _1647 = -_1445;
    float _1648 = (-_1449) + 9.9999997473787516355514526367188e-05;
    float _1649 = _153;
    float _1641 = _129(_1647, _1648, _1649);
    float _1652 = _1641 * _1641;
    float _1656 = dot(_1459, _1590);
    vec4 _1675 = _1444;
    vec3 _1677 = _1675.xyz + ((_788.lightColor.xyz * (((_1656 * _1652) * 0.0500000007450580596923828125) * _788.lightIntensity)) * _788.lightColor.w);
    _1444.x = _1677.x;
    _1444.y = _1677.y;
    _1444.z = _1677.z;
    return _1444;
}

void main()
{
    vec2 _1687 = (_788.localToTextureTransform * vec3((texCoord * _788.localCenter) * 2.0, 1.0)).xy;
    vec2 _1702 = (_788.textureToLocalTransform * vec3(_1687, 1.0)).xy;
    vec2 _1716 = _1702 - _788.localCenter;
    vec2 _1717 = _788.localCenter;
    float _1711 = _119(_1716, _1717);
    float _1722 = _1711;
    float _1721 = _135(_1722);
    if (_788.renderMode == 1)
    {
        fragColor = vec4(_1721);
        return;
    }
    vec2 _1736 = _1702;
    float _1738 = _1711;
    fragColor = _154(_1736, _1738) * _788.colorModulator;
}

