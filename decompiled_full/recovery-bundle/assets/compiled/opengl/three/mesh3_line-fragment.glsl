#version 330

layout(std140) uniform FragmentCustomUniforms
{
    int fillType;
    float paintOpacity;
    vec2 shapeSize;
    vec4 paintColor;
    mat3 paintCoordinateTransform;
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
    mat3 localToTextureTransform;
    vec2 textureTileFraction;
    int clipTextureCoordinates;
    int repeatTexture;
    int patternTileType;
    int useImageFilters;
    vec4 imageFilterPrimary;
    vec3 imageFilterSecondary;
    vec4 colorModulator;
} _369;

uniform sampler2D Sampler0;

in vec4 vertexColor;
in vec2 paintCoord;
noperspective in float lineSide;
flat in float lineHalfWidth;
layout(location = 0) out vec4 fragColor;

vec3 _47(vec3 _46)
{
    vec3 _227 = _46 / vec3(12.9200000762939453125);
    vec3 _232 = pow((_46 + vec3(0.054999999701976776123046875)) / vec3(1.05499994754791259765625), vec3(2.400000095367431640625));
    bvec3 _249 = lessThanEqual(_46, vec3(0.040449999272823333740234375));
    return vec3(_249.x ? _227.x : _232.x, _249.y ? _227.y : _232.y, _249.z ? _227.z : _232.z);
}

vec3 _53(vec3 _52)
{
    return mat3(vec3(1.224745273590087890625, -0.042057968676090240478515625, -0.01964226923882961273193359375), vec3(-0.22490437328815460205078125, 1.04208099842071533203125, -0.07865490019321441650390625), vec3(0.0, 0.0, 1.0985372066497802734375)) * _52;
}

vec3 _50(vec3 _49)
{
    vec3 _253 = _49 * 12.9200000762939453125;
    vec3 _256 = (pow(max(_49, vec3(0.0)), vec3(0.4166666567325592041015625)) * 1.05499994754791259765625) - vec3(0.054999999701976776123046875);
    bvec3 _271 = lessThanEqual(_49, vec3(0.003130800090730190277099609375));
    return vec3(_271.x ? _253.x : _256.x, _271.y ? _253.y : _256.y, _271.z ? _253.z : _256.z);
}

float _8()
{
    return fract(sin(dot(vec2(12.98980045318603515625, 78.233001708984375), gl_FragCoord.xy)) * 43758.546875);
}

vec4 _14(vec4 _13)
{
    float _105 = (_8() - 0.5) * 0.007842999882996082305908203125;
    vec4 _118;
    if (_13.w > 0.0)
    {
        _118 = vec4(clamp(_13.xyz + vec3(_105), vec3(0.0), vec3(1.0)), _13.w);
    }
    else
    {
        _118 = _13;
    }
    return _118;
}

float _34(vec2 _32, mat3 _33)
{
    vec2 _180 = (_33 * vec3(_32, 1.0)).xy;
    return length(_180);
}

float _38(vec2 _36, mat3 _37)
{
    vec2 _192 = (_37 * vec3(_36, 1.0)).xy;
    return fract((atan(_192.y, _192.x) / 6.283185482025146484375) + 1.0);
}

float _42(vec2 _40, mat3 _41)
{
    vec2 _211 = abs((_41 * vec3(_40, 1.0)).xy);
    return _211.x + _211.y;
}

float _30(vec2 _28, mat3 _29)
{
    return (_29 * vec3(_28, 1.0)).x;
}

float _22(vec2 _20, float _21)
{
    vec2 _141 = _20 - vec2(0.5);
    vec2 _145 = vec2(cos(_21), sin(_21));
    float _151 = max(abs(_145.x) + abs(_145.y), 9.9999997473787516355514526367188e-06);
    return (dot(_141, _145) / _151) + 0.5;
}

vec4 _73(float _70, int _71, int _72)
{
    float _347 = clamp(_70, 0.0, 1.0);
    if (_72 <= 0)
    {
        return vec4(1.0);
    }
    bool _359 = _72 == 1;
    bool _376;
    if (!_359)
    {
        _376 = _347 <= _369.stopOffsets[_71];
    }
    else
    {
        _376 = _359;
    }
    if (_376)
    {
        return _369.stopColors[_71];
    }
    float _427;
    for (int _385 = 0; _385 < 63; _385++)
    {
        if (_385 >= (_72 - 1))
        {
            break;
        }
        int _401 = _71 + _385;
        float _405 = _369.stopOffsets[_401];
        float _409 = _369.stopOffsets[_401 + 1];
        if ((_347 >= _405) && (_347 <= _409))
        {
            if (_409 > _405)
            {
                _427 = (_347 - _405) / (_409 - _405);
            }
            else
            {
                _427 = 0.0;
            }
            float _423 = _427;
            return mix(_369.stopColors[_401], _369.stopColors[_401 + 1], vec4(_423));
        }
    }
    return _369.stopColors[(_71 + _72) - 1];
}

vec4 _77(vec2 _76)
{
    if (_369.gradientType == 0)
    {
        vec2 _467 = clamp(_76, vec2(0.0), vec2(1.0));
        vec4 _472 = mix(_369.topLeft, _369.topRight, vec4(_467.x));
        vec4 _483 = mix(_369.bottomLeft, _369.bottomRight, vec4(_467.x));
        vec4 _494 = mix(_472, _483, vec4(_467.y));
        if (_369.gradientColorSpace == 1)
        {
            vec3 _507 = _494.xyz;
            vec3 _511 = _47(_507);
            vec3 _513 = _53(_511);
            vec3 _514 = _50(_513);
            _494.x = _514.x;
            _494.y = _514.y;
            _494.z = _514.z;
        }
        vec4 _522 = _494;
        return _14(_522);
    }
    float _532;
    if (_369.gradientType == 2)
    {
        vec2 _534 = _76;
        mat3 _536 = _369.paintTransform;
        _532 = _34(_534, _536);
    }
    else
    {
        if (_369.gradientType == 3)
        {
            vec2 _548 = _76;
            mat3 _550 = _369.paintTransform;
            _532 = _38(_548, _550);
        }
        else
        {
            if (_369.gradientType == 4)
            {
                vec2 _561 = _76;
                mat3 _563 = _369.paintTransform;
                _532 = _42(_561, _563);
            }
            else
            {
                float _572;
                if (_369.useGradientTransform == 1)
                {
                    vec2 _575 = _76;
                    mat3 _577 = _369.paintTransform;
                    _572 = _30(_575, _577);
                }
                else
                {
                    vec2 _583 = _76;
                    float _585 = _369.gradientAngle;
                    _572 = _22(_583, _585);
                }
                _532 = _572;
            }
        }
    }
    float _592 = _532;
    int _594 = 0;
    int _595 = _369.stopCount;
    vec4 _590 = _73(_592, _594, _595);
    if (_369.gradientColorSpace == 1)
    {
        vec3 _604 = _590.xyz;
        vec3 _608 = _47(_604);
        vec3 _610 = _53(_608);
        vec3 _611 = _50(_610);
        _590.x = _611.x;
        _590.y = _611.y;
        _590.z = _611.z;
    }
    vec4 _618 = _590;
    return _14(_618);
}

vec3 _58(vec2 _56, vec2 _57)
{
    float _290 = max(_57.y / 3.0, 9.9999997473787516355514526367188e-06);
    vec2 _296 = floor((_56 * _57) / vec2(_290));
    float _304 = mod(_296.x + _296.y, 2.0);
    return mix(vec3(1.0), vec3(0.88235294818878173828125), vec3(_304));
}

vec4 _65(vec2 _61, vec2 _62, vec4 _63, vec4 _64)
{
    vec2 _321 = _61;
    vec2 _323 = _62;
    vec3 _320 = _58(_321, _323);
    vec3 _326 = mix(_320, _63.xyz, vec3(clamp(_63.w, 0.0, 1.0)));
    return vec4(_326 * _64.xyz, _64.w);
}

vec3 _80(inout vec3 _79)
{
    if (_369.useImageFilters == 0)
    {
        return _79;
    }
    float _631 = _369.imageFilterPrimary.x;
    float _635 = _369.imageFilterPrimary.y;
    float _638 = _369.imageFilterPrimary.z;
    float _641 = _369.imageFilterPrimary.w;
    float _644 = _369.imageFilterSecondary.x;
    float _648 = _369.imageFilterSecondary.y;
    float _651 = _369.imageFilterSecondary.z;
    _79 *= exp2(_631);
    _79 = ((_79 - vec3(0.5)) * (1.0 + _635)) + vec3(0.5);
    float _666 = dot(_79, vec3(0.2125999927520751953125, 0.715200006961822509765625, 0.072200000286102294921875));
    _79 = mix(vec3(_666), _79, vec3(1.0 + _638));
    _79 += (vec3(_641, (-abs(_641)) * 0.25, -_641) * 0.100000001490116119384765625);
    _79 += (vec3(_644 * 0.25, -_644, _644 * 0.25) * 0.100000001490116119384765625);
    float _703 = smoothstep(0.5, 1.0, _666);
    float _706 = 1.0 - smoothstep(0.0, 0.5, _666);
    _79 += vec3((_648 * _703) * 0.25);
    _79 += vec3((_651 * _706) * 0.25);
    return clamp(_79, vec3(0.0), vec3(1.0));
}

vec4 _89(sampler2D _86, vec2 _87, vec2 _88)
{
    vec2 _730 = (_369.paintCoordinateTransform * vec3(_87, 1.0)).xy;
    vec2 _739 = (_369.paintCoordinateTransform * vec3(_88, 1.0)).xy;
    if (_369.fillType == 1)
    {
        vec2 _754 = _730;
        vec4 _753 = _77(_754);
        _753.w *= _369.paintOpacity;
        return _753;
    }
    if (_369.fillType == 3)
    {
        vec2 _770 = _730;
        vec2 _785 = _730;
        vec2 _787 = _369.shapeSize;
        vec4 _791 = _77(_770);
        vec4 _792 = vec4(_369.paintColor.xyz, _369.paintColor.w * _369.paintOpacity);
        return _65(_785, _787, _791, _792);
    }
    if (_369.fillType == 2)
    {
        vec2 _800 = (_369.localToTextureTransform * vec3(_739, 1.0)).xy;
        if (_369.patternTileType == 1)
        {
            float _816 = floor(_800.y);
            _800.x += (mod(_816, 2.0) * 0.5);
        }
        else
        {
            if (_369.patternTileType == 2)
            {
                float _833 = floor(_800.x);
                _800.y += (mod(_833, 2.0) * 0.5);
            }
        }
        vec2 _849;
        if (_369.repeatTexture == 1)
        {
            _849 = fract(_800);
        }
        else
        {
            _849 = _800;
        }
        vec2 _844 = _849;
        if (any(greaterThan(_844, _369.textureTileFraction)))
        {
            return vec4(0.0);
        }
        bool _871 = _369.clipTextureCoordinates == 1;
        bool _881;
        if (_871)
        {
            _881 = any(notEqual(clamp(_800, vec2(0.0), vec2(1.0)), _800));
        }
        else
        {
            _881 = _871;
        }
        if (_881)
        {
            return vec4(0.0);
        }
        vec4 _885 = texture(_86, _844 / _369.textureTileFraction);
        vec3 _892 = _885.xyz;
        vec3 _895 = _80(_892);
        _885.x = _895.x;
        _885.y = _895.y;
        _885.z = _895.z;
        vec4 _907;
        if (_369.gradientType == (-1))
        {
            _907 = _369.paintColor;
        }
        else
        {
            vec2 _913 = _730;
            _907 = _77(_913);
        }
        vec4 _902 = _907;
        vec4 _917 = _902 * _885;
        _917.w *= _369.paintOpacity;
        return _917;
    }
    vec4 _929 = _369.paintColor;
    _929.w *= _369.paintOpacity;
    return _929;
}

void main()
{
    vec2 _947 = paintCoord;
    vec2 _949 = paintCoord;
    vec4 _941 = (vertexColor * _89(Sampler0, _947, _949)) * _369.colorModulator;
    float _957 = abs(lineSide);
    float _962 = 1.0 - smoothstep(lineHalfWidth, lineHalfWidth + 1.0, _957);
    _941.w *= _962;
    if (_941.w <= 0.0)
    {
        discard;
    }
    fragColor = _941;
}

