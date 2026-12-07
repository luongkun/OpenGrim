__int64 *__fastcall sub_46EF35BE0CB0(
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
        __int64 (__fastcall *a36)(),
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
  void *v67; // [rsp+278h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      v67 = &unk_46EF43E2EF42;
      a5 = &unk_46EF43E2E713;
      a6 = sub_46EF35D3D3D0;
      a7 = &unk_46EF43E2EF45;
      a8 = &unk_46EF43E2E713;
      a9 = sub_46EF35D3DF80;
      a10 = &unk_46EF43E2EF48;
      a11 = &unk_46EF43E2EF60;
      a12 = sub_46EF35D3EAA0;
      a13 = &unk_46EF43E2EF75;
      a14 = &unk_46EF43E2E713;
      a15 = sub_46EF35D3F6F0;
      a16 = &unk_46EF43E2EF7E;
      a17 = &unk_46EF43E2EF90;
      a18 = sub_46EF35D40430;
      a19 = &unk_46EF43E2EFA6;
      a20 = &unk_46EF43E2EFA9;
      a21 = sub_46EF35D411A0;
      a22 = &unk_46EF43E2EFB2;
      a23 = &unk_46EF43E2E713;
      a24 = sub_46EF35D412A0;
      a25 = &unk_46EF43E2EFB5;
      a26 = &unk_46EF43E2E713;
      a27 = sub_46EF35D413A0;
      a28 = &unk_46EF43E2EFB8;
      a29 = &unk_46EF43E2E713;
      a30 = sub_46EF35D414A0;
      a31 = &unk_46EF43E2EFBB;
      a32 = &unk_46EF43E2EFBE;
      a33 = sub_46EF35D415A0;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2E238;
      a36 = sub_46EF35D416B0;
      a37 = &unk_46EF43E2E227;
      a38 = &unk_46EF43E2E23E;
      a39 = sub_46EF35D426D0;
      a40 = &unk_46EF43E2E242;
      a41 = &unk_46EF43E2E250;
      a42 = sub_46EF35D43030;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2E270;
      a45 = sub_46EF35D43810;
      a46 = &unk_46EF43E2E242;
      a47 = &unk_46EF43E2E270;
      a48 = sub_46EF35D43C90;
      a49 = &unk_46EF43E2E2C0;
      a50 = &unk_46EF43E2E2D0;
      a51 = sub_46EF35D44070;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E2F0;
      a54 = sub_46EF35D46080;
      a55 = &unk_46EF43E2E242;
      a56 = &unk_46EF43E2E2F0;
      a57 = sub_46EF35D46800;
      a58 = &unk_46EF43E2E354;
      a59 = &unk_46EF43E2E360;
      a60 = sub_46EF35D46C60;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E380;
      a63 = sub_46EF35D4A180;
      a64 = &unk_46EF43E2E227;
      STACK[0x460] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x468] = (unsigned __int64)sub_46EF35D4BFA0;
      STACK[0x470] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x478] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x480] = (unsigned __int64)sub_46EF35D4C650;
      STACK[0x488] = (unsigned __int64)&unk_46EF43E2EFD0;
      STACK[0x490] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x498] = (unsigned __int64)sub_46EF35D4D800;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            23);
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
