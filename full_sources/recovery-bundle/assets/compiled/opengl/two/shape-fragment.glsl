#version 330

layout(std140) uniform FragmentCustomUniforms
{
    vec2 shapeSize;
    vec2 quadSize;
    vec2 mergeOffset;
    vec2 mergeHalfSize;
    vec4 mergeRadii;
    float mergeBlend;
    vec4 cornerRadii;
    vec4 cornerSmoothing;
    float smoothness;
    float innerSmoothness;
    float strokeThickness;
    int shapeType;
    int strokeMask;
    int paintType;
    vec4 colorModulator;
    vec4 topLeft;
    vec4 bottomLeft;
    vec4 topRight;
    vec4 bottomRight;
    int gradientType;
    int stopCount;
    vec4 stopColors[64];
    float stopOffsets[64];
    float gradientAngle;
    mat3 paintTransform;
    int gradientColorSpace;
    int useGradientTransform;
} _943;

uniform sampler2D inTexture;

in vec4 vertexColor;
in vec2 fragCoord;
in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

float _84(vec2 _82, vec2 _83)
{
    vec2 _561 = max(_83, vec2(9.9999997473787516355514526367188e-06));
    float _565 = length(_82 / _561);
    float _570 = length(_82 / (_561 * _561));
    if (_570 <= 9.9999997473787516355514526367188e-06)
    {
        return -min(_561.x, _561.y);
    }
    return (_565 * (_565 - 1.0)) / _570;
}

float _62(vec2 _60, vec4 _61)
{
    float _390;
    if (_60.x > 0.0)
    {
        float _396;
        if (_60.y > 0.0)
        {
            _396 = _61.x;
        }
        else
        {
            _396 = _61.y;
        }
        _390 = _396;
    }
    else
    {
        float _409;
        if (_60.y > 0.0)
        {
            _409 = _61.z;
        }
        else
        {
            _409 = _61.w;
        }
        _390 = _409;
    }
    return _390;
}

float _66(vec2 _64, vec4 _65)
{
    float _425;
    if (_64.x > 0.0)
    {
        float _431;
        if (_64.y > 0.0)
        {
            _431 = _65.x;
        }
        else
        {
            _431 = _65.y;
        }
        _425 = _431;
    }
    else
    {
        float _444;
        if (_64.y > 0.0)
        {
            _444 = _65.z;
        }
        else
        {
            _444 = _65.w;
        }
        _425 = _444;
    }
    return _425;
}

float _79(vec2 _75, vec2 _76, vec4 _77, vec4 _78)
{
    if (all(equal(_77, vec4(0.0))))
    {
        vec2 _501 = abs(_75) - _76;
        return max(_501.x, _501.y);
    }
    vec2 _513 = _75;
    vec4 _515 = _77;
    float _512 = _62(_513, _515);
    vec2 _518 = (abs(_75) - _76) + vec2(_512);
    vec2 _526 = max(_518, vec2(0.0));
    vec2 _530 = _75;
    vec4 _532 = _78;
    float _529 = max(_66(_530, _532), 1.0);
    float _536 = pow(pow(_526.x, _529) + pow(_526.y, _529), 1.0 / _529);
    return (min(max(_518.x, _518.y), 0.0) + _536) - _512;
}

float _72(vec2 _69, vec2 _70, vec4 _71)
{
    vec4 _456 = clamp(_71, vec4(0.0), vec4(min(_70.x, _70.y)));
    vec2 _467 = _69;
    vec4 _469 = _456;
    float _466 = _62(_467, _469);
    vec2 _472 = (abs(_69) - _70) + vec2(_466);
    return (min(max(_472.x, _472.y), 0.0) + length(max(_472, vec2(0.0)))) - _466;
}

float _94(vec2 _89, vec2 _90, vec4 _91, vec4 _92, int _93)
{
    if (_93 == 3)
    {
        vec2 _601 = _89;
        vec2 _603 = _90;
        return _84(_601, _603);
    }
    if (all(equal(_91, vec4(0.0))))
    {
        vec2 _612 = abs(_89) - _90;
        return max(_612.x, _612.y);
    }
    if (_93 == 1)
    {
        vec2 _628 = _89;
        vec2 _630 = _90;
        vec4 _632 = _91;
        vec4 _634 = _92;
        return _79(_628, _630, _632, _634);
    }
    vec2 _638 = _89;
    vec2 _640 = _90;
    vec4 _642 = _91;
    return _72(_638, _640, _642);
}

float _100(float _97, float _98, float _99)
{
    float _647 = max(_99, 9.9999999747524270787835121154785e-07);
    float _651 = clamp(0.5 + ((0.5 * (_98 - _97)) / _647), 0.0, 1.0);
    return mix(_98, _97, _651) - ((_647 * _651) * (1.0 - _651));
}

float _110(float _107, float _108, float _109)
{
    float _682 = max(_109, 9.9999997473787516355514526367188e-06);
    return 1.0 - smoothstep(_108 - _682, _108, _107);
}

float _119(float _113, vec4 _114, int _115, float _116, float _117, float _118)
{
    if (all(equal(_114, vec4(0.0))))
    {
        float _699 = 1.0 - step(1.0, _113);
        if (_115 == 1)
        {
            float _707 = smoothstep((1.0 - _116) - _118, 1.0 - _116, _113);
            return _707 * _699;
        }
        return _699;
    }
    if (_115 == 1)
    {
        float _726 = smoothstep(((1.0 - _116) - _118) - _117, (1.0 - _116) - _117, _113);
        float _740 = _113;
        float _742 = 1.0;
        float _743 = _117;
        float _739 = _110(_740, _742, _743);
        return _726 * _739;
    }
    float _750 = _113;
    float _752 = 1.0;
    float _753 = _117;
    return _110(_750, _752, _753);
}

float _147(vec2 _134, vec2 _135, vec4 _136, vec4 _137, int _138, int _139, float _140, float _141, float _142, vec2 _143, vec2 _144, vec4 _145, float _146)
{
    vec2 _819 = _134;
    vec2 _821 = _135 - vec2(1.0);
    vec4 _822 = _136;
    vec4 _824 = _137;
    int _826 = _138;
    float _816 = _94(_819, _821, _822, _824, _826);
    vec2 _835 = _134 - _143;
    vec2 _836 = _144 - vec2(1.0);
    vec4 _837 = _145;
    vec4 _839 = _137;
    int _841 = _138;
    float _829 = _94(_835, _836, _837, _839, _841);
    float _844 = _816;
    float _846 = _829;
    float _848 = _146;
    float _851 = _100(_844, _846, _848);
    vec4 _852 = _136;
    int _854 = _139;
    float _856 = _140;
    float _858 = _141;
    float _860 = _142;
    return _119(_851, _852, _854, _856, _858, _860);
}

float _105(float _103, float _104)
{
    return max(_103, -(_103 + max(_104, 0.0)));
}

float _10(float _9)
{
    float _174 = max(fwidth(_9), 9.9999997473787516355514526367188e-06);
    return 1.0 - smoothstep((-0.5) * _174, 0.5 * _174, _9);
}

float _131(vec2 _122, vec2 _123, vec4 _124, vec4 _125, int _126, int _127, float _128, float _129, float _130)
{
    if (_126 == 3)
    {
        vec2 _763 = _122;
        vec2 _765 = _123;
        vec4 _767 = _124;
        vec4 _769 = _125;
        int _771 = _126;
        float _762 = _94(_763, _765, _767, _769, _771);
        if (_127 == 1)
        {
            float _778 = _762;
            float _780 = _128;
            _762 = _105(_778, _780);
        }
        float _783 = _762;
        return _10(_783);
    }
    vec2 _791 = _122;
    vec2 _793 = _123 - vec2(1.0);
    vec4 _794 = _124;
    vec4 _796 = _125;
    int _798 = _126;
    float _787 = _94(_791, _793, _794, _796, _798);
    float _801 = _787;
    vec4 _803 = _124;
    int _805 = _127;
    float _807 = _128;
    float _809 = _129;
    float _811 = _130;
    return _119(_801, _803, _805, _807, _809, _811);
}

vec3 _51(vec3 _50)
{
    vec3 _324 = _50 / vec3(12.9200000762939453125);
    vec3 _329 = pow((_50 + vec3(0.054999999701976776123046875)) / vec3(1.05499994754791259765625), vec3(2.400000095367431640625));
    bvec3 _346 = lessThanEqual(_50, vec3(0.040449999272823333740234375));
    return vec3(_346.x ? _324.x : _329.x, _346.y ? _324.y : _329.y, _346.z ? _324.z : _329.z);
}

vec3 _57(vec3 _56)
{
    return mat3(vec3(1.224745273590087890625, -0.042057968676090240478515625, -0.01964226923882961273193359375), vec3(-0.22490437328815460205078125, 1.04208099842071533203125, -0.07865490019321441650390625), vec3(0.0, 0.0, 1.0985372066497802734375)) * _56;
}

vec3 _54(vec3 _53)
{
    vec3 _350 = _53 * 12.9200000762939453125;
    vec3 _353 = (pow(max(_53, vec3(0.0)), vec3(0.4166666567325592041015625)) * 1.05499994754791259765625) - vec3(0.054999999701976776123046875);
    bvec3 _368 = lessThanEqual(_53, vec3(0.003130800090730190277099609375));
    return vec3(_368.x ? _350.x : _353.x, _368.y ? _350.y : _353.y, _368.z ? _350.z : _353.z);
}

float _13()
{
    return fract(sin(dot(vec2(12.98980045318603515625, 78.233001708984375), gl_FragCoord.xy)) * 43758.546875);
}

vec4 _19(vec4 _18)
{
    float _205 = (_13() - 0.5) * 0.007842999882996082305908203125;
    vec4 _217;
    if (_18.w > 0.0)
    {
        _217 = vec4(clamp(_18.xyz + vec3(_205), vec3(0.0), vec3(1.0)), _18.w);
    }
    else
    {
        _217 = _18;
    }
    return _217;
}

float _38(vec2 _36, mat3 _37)
{
    vec2 _277 = (_37 * vec3(_36, 1.0)).xy;
    return length(_277);
}

float _42(vec2 _40, mat3 _41)
{
    vec2 _289 = (_41 * vec3(_40, 1.0)).xy;
    return fract((atan(_289.y, _289.x) / 6.283185482025146484375) + 1.0);
}

float _46(vec2 _44, mat3 _45)
{
    vec2 _308 = abs((_45 * vec3(_44, 1.0)).xy);
    return _308.x + _308.y;
}

float _34(vec2 _32, mat3 _33)
{
    return (_33 * vec3(_32, 1.0)).x;
}

float _26(vec2 _24, float _25)
{
    vec2 _239 = _24 - vec2(0.5);
    vec2 _243 = vec2(cos(_25), sin(_25));
    float _249 = max(abs(_243.x) + abs(_243.y), 9.9999997473787516355514526367188e-06);
    return (dot(_239, _243) / _249) + 0.5;
}

vec4 _165(float _162, int _163, int _164)
{
    float _922 = clamp(_162, 0.0, 1.0);
    if (_164 <= 0)
    {
        return vec4(1.0);
    }
    bool _933 = _164 == 1;
    bool _950;
    if (!_933)
    {
        _950 = _922 <= _943.stopOffsets[_163];
    }
    else
    {
        _950 = _933;
    }
    if (_950)
    {
        return _943.stopColors[_163];
    }
    float _1001;
    for (int _959 = 0; _959 < 63; _959++)
    {
        if (_959 >= (_164 - 1))
        {
            break;
        }
        int _975 = _163 + _959;
        float _979 = _943.stopOffsets[_975];
        float _983 = _943.stopOffsets[_975 + 1];
        if ((_922 >= _979) && (_922 <= _983))
        {
            if (_983 > _979)
            {
                _1001 = (_922 - _979) / (_983 - _979);
            }
            else
            {
                _1001 = 0.0;
            }
            float _997 = _1001;
            return mix(_943.stopColors[_975], _943.stopColors[_975 + 1], vec4(_997));
        }
    }
    return _943.stopColors[(_163 + _164) - 1];
}

vec4 _169(vec2 _168)
{
    if (_943.gradientType == 0)
    {
        vec2 _1041 = clamp(_168, vec2(0.0), vec2(1.0));
        vec4 _1046 = mix(_943.topLeft, _943.topRight, vec4(_1041.x));
        vec4 _1057 = mix(_943.bottomLeft, _943.bottomRight, vec4(_1041.x));
        vec4 _1068 = mix(_1046, _1057, vec4(_1041.y));
        if (_943.gradientColorSpace == 1)
        {
            vec3 _1081 = _1068.xyz;
            vec3 _1085 = _51(_1081);
            vec3 _1087 = _57(_1085);
            vec3 _1088 = _54(_1087);
            _1068.x = _1088.x;
            _1068.y = _1088.y;
            _1068.z = _1088.z;
        }
        vec4 _1095 = _1068;
        return _19(_1095);
    }
    float _1105;
    if (_943.gradientType == 2)
    {
        vec2 _1107 = _168;
        mat3 _1109 = _943.paintTransform;
        _1105 = _38(_1107, _1109);
    }
    else
    {
        if (_943.gradientType == 3)
        {
            vec2 _1120 = _168;
            mat3 _1122 = _943.paintTransform;
            _1105 = _42(_1120, _1122);
        }
        else
        {
            if (_943.gradientType == 4)
            {
                vec2 _1133 = _168;
                mat3 _1135 = _943.paintTransform;
                _1105 = _46(_1133, _1135);
            }
            else
            {
                float _1144;
                if (_943.useGradientTransform == 1)
                {
                    vec2 _1147 = _168;
                    mat3 _1149 = _943.paintTransform;
                    _1144 = _34(_1147, _1149);
                }
                else
                {
                    vec2 _1155 = _168;
                    float _1157 = _943.gradientAngle;
                    _1144 = _26(_1155, _1157);
                }
                _1105 = _1144;
            }
        }
    }
    float _1164 = _1105;
    int _1166 = 0;
    int _1167 = _943.stopCount;
    vec4 _1162 = _165(_1164, _1166, _1167);
    if (_943.gradientColorSpace == 1)
    {
        vec3 _1176 = _1162.xyz;
        vec3 _1180 = _51(_1176);
        vec3 _1182 = _57(_1180);
        vec3 _1183 = _54(_1182);
        _1162.x = _1183.x;
        _1162.y = _1183.y;
        _1162.z = _1183.z;
    }
    vec4 _1190 = _1162;
    return _19(_1190);
}

vec3 _152(vec2 _150, vec2 _151)
{
    float _865 = max(_151.y / 3.0, 9.9999997473787516355514526367188e-06);
    vec2 _871 = floor((_150 * _151) / vec2(_865));
    float _879 = mod(_871.x + _871.y, 2.0);
    return mix(vec3(1.0), vec3(0.88235294818878173828125), vec3(_879));
}

vec4 _159(vec2 _155, vec2 _156, vec4 _157, vec4 _158)
{
    vec2 _896 = _155;
    vec2 _898 = _156;
    vec3 _895 = _152(_896, _898);
    vec3 _901 = mix(_895, _157.xyz, vec3(clamp(_157.w, 0.0, 1.0)));
    return vec4(_901 * _158.xyz, _158.w);
}

vec4 _172()
{
    if (_943.paintType == 2)
    {
        vec4 _1206;
        if (_943.gradientType == (-1))
        {
            _1206 = vertexColor;
        }
        else
        {
            vec2 _1214 = fragCoord;
            _1206 = _169(_1214) * vertexColor;
        }
        vec4 _1201 = _1206;
        return texture(inTexture, texCoord) * _1201;
    }
    if (_943.paintType == 3)
    {
        vec2 _1236 = fragCoord;
        vec2 _1239 = fragCoord;
        vec2 _1241 = _943.shapeSize;
        vec4 _1245 = _169(_1236);
        vec4 _1246 = vertexColor;
        return _159(_1239, _1241, _1245, _1246);
    }
    if (_943.paintType == 1)
    {
        vec2 _1256 = fragCoord;
        vec4 _1255 = _169(_1256);
        _1255.w *= vertexColor.w;
        return _1255;
    }
    return vertexColor;
}

void main()
{
    bool _1275 = _943.mergeHalfSize.x > 0.0;
    bool _1281;
    if (_1275)
    {
        _1281 = _943.mergeHalfSize.y > 0.0;
    }
    else
    {
        _1281 = _1275;
    }
    bool _1272 = _1281;
    vec2 _1284;
    if (_1272)
    {
        _1284 = _943.quadSize;
    }
    else
    {
        _1284 = _943.shapeSize;
    }
    vec2 _1282 = _1284;
    vec2 _1293 = _943.shapeSize * 0.5;
    vec2 _1297 = (_1282 * 0.5) - (fragCoord * _1282);
    float _1306;
    if (_1272)
    {
        vec2 _1317 = _1297;
        vec2 _1319 = _1293;
        vec4 _1321 = _943.cornerRadii;
        vec4 _1324 = _943.cornerSmoothing;
        int _1327 = _943.shapeType;
        int _1330 = _943.strokeMask;
        float _1333 = _943.strokeThickness;
        float _1336 = _943.smoothness;
        float _1339 = _943.innerSmoothness;
        vec2 _1342 = _943.mergeOffset;
        vec2 _1345 = _943.mergeHalfSize;
        vec4 _1348 = _943.mergeRadii;
        float _1351 = _943.mergeBlend;
        _1306 = _147(_1317, _1319, _1321, _1324, _1327, _1330, _1333, _1336, _1339, _1342, _1345, _1348, _1351);
    }
    else
    {
        vec2 _1356 = _1297;
        vec2 _1358 = _1293;
        vec4 _1360 = _943.cornerRadii;
        vec4 _1363 = _943.cornerSmoothing;
        int _1366 = _943.shapeType;
        int _1369 = _943.strokeMask;
        float _1372 = _943.strokeThickness;
        float _1375 = _943.smoothness;
        float _1378 = _943.innerSmoothness;
        _1306 = _131(_1356, _1358, _1360, _1363, _1366, _1369, _1372, _1375, _1378);
    }
    float _1304 = _1306;
    vec4 _1383 = _172();
    _1383.w *= _1304;
    fragColor = _1383 * _943.colorModulator;
}

