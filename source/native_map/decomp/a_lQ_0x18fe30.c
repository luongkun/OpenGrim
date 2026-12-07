__int64 *__fastcall sub_46EF35C7FE30(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        __int64 (__fastcall *a18)(),
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
        void *a34,
        void *a35,
        void *a36,
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)(),
        void *a40,
        void *a41,
        __int64 (__fastcall *a42)(),
        void *a43,
        void *a44,
        __int64 (__fastcall *a45)(),
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        __int64 (__fastcall *a51)(),
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)(),
        void *a55,
        void *a56,
        __int64 (__fastcall *a57)(),
        void *a58,
        void *a59,
        __int64 (__fastcall *a60)(),
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+288h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      v67 = &unk_46EF43E2E781;
      a5 = &unk_46EF43E43452;
      a6 = sub_46EF3BE3A2E0;
      a7 = &unk_46EF43E2F33E;
      a8 = &unk_46EF43E4345C;
      a9 = sub_46EF3BE3B3D0;
      a10 = &unk_46EF43E2F4EC;
      a11 = &unk_46EF43E4346B;
      a12 = sub_46EF3BE3CA00;
      a13 = &unk_46EF43E2F3F2;
      a14 = &unk_46EF43E43477;
      a15 = sub_46EF3BE40200;
      a16 = &unk_46EF43E2F33C;
      a17 = &unk_46EF43E43477;
      a18 = sub_46EF3BE42EB0;
      a19 = &unk_46EF43E2E56E;
      a20 = &unk_46EF43E2E980;
      a21 = sub_46EF3BE435B0;
      a22 = &unk_46EF43E2E2C0;
      a23 = &unk_46EF43E32782;
      a24 = sub_46EF3BE46D10;
      a25 = &unk_46EF43E2E56A;
      a26 = &unk_46EF43E2FA91;
      a27 = sub_46EF3BE46EB0;
      a28 = &unk_46EF43E2E64C;
      a29 = &unk_46EF43E2E23E;
      a30 = sub_46EF3BE478F0;
      a31 = &unk_46EF43E43483;
      a32 = &unk_46EF43E434A0;
      a33 = sub_46EF3BE484F0;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E32630;
      a36 = &unk_46EF3BE48F50;
      a37 = &unk_46EF43E2E227;
      a38 = &unk_46EF43E2E238;
      a39 = sub_46EF3BE48F60;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2E23E;
      a42 = sub_46EF3BE49E20;
      a43 = &unk_46EF43E2E242;
      a44 = &unk_46EF43E2E250;
      a45 = sub_46EF3BE4DD40;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E270;
      a48 = sub_46EF3BE4E520;
      a49 = &unk_46EF43E2E242;
      a50 = &unk_46EF43E2E270;
      a51 = sub_46EF3BE4E9A0;
      a52 = &unk_46EF43E2E2C0;
      a53 = &unk_46EF43E2E2D0;
      a54 = sub_46EF3BE4ED80;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E2F0;
      a57 = sub_46EF3BE50D90;
      a58 = &unk_46EF43E2E242;
      a59 = &unk_46EF43E2E2F0;
      a60 = sub_46EF3BE51510;
      a61 = &unk_46EF43E2E354;
      a62 = &unk_46EF43E2E360;
      a63 = sub_46EF3BE51970;
      a64 = &unk_46EF43E2E227;
      STACK[0x470] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x478] = (unsigned __int64)sub_46EF3BE54E90;
      STACK[0x480] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x488] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x490] = (unsigned __int64)sub_46EF3BE56CA0;
      STACK[0x498] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x4A0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x4A8] = (unsigned __int64)sub_46EF3BE57320;
      STACK[0x4B0] = (unsigned __int64)&unk_46EF43E434D0;
      STACK[0x4B8] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x4C0] = (unsigned __int64)sub_46EF3BE584D0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            24);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 1824LL))(v66);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 128LL))(v66);
      }
    }
  }
  return result;
}
