__int64 *__fastcall sub_46EF35C904B0(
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
        void *a27,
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
  void *v67; // [rsp+248h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      v67 = &unk_46EF43E2E64C;
      a5 = &unk_46EF43E2E564;
      a6 = sub_46EF3FE118B0;
      a7 = &unk_46EF43E2EDEE;
      a8 = &unk_46EF43E455E2;
      a9 = sub_46EF3FE13DF0;
      a10 = &unk_46EF43E2EDFF;
      a11 = &unk_46EF43E2E713;
      a12 = sub_46EF3FE13EF0;
      a13 = &unk_46EF43E2E354;
      a14 = &unk_46EF43E2E713;
      a15 = sub_46EF3FE13FF0;
      a16 = &unk_46EF43E2E2C0;
      a17 = &unk_46EF43E2E713;
      a18 = sub_46EF3FE140F0;
      a19 = &unk_46EF43E2E85E;
      a20 = &unk_46EF43E2EFBE;
      a21 = sub_46EF3FE141F0;
      a22 = &unk_46EF43E2E81E;
      a23 = &unk_46EF43E2E713;
      a24 = sub_46EF3FE14300;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E229;
      a27 = &unk_46EF3FE14400;
      a28 = &unk_46EF43E2E227;
      a29 = &unk_46EF43E2E238;
      a30 = sub_46EF3FE14410;
      a31 = &unk_46EF43E2E227;
      a32 = &unk_46EF43E2E23E;
      a33 = sub_46EF3FE15430;
      a34 = &unk_46EF43E2E242;
      a35 = &unk_46EF43E2E250;
      a36 = sub_46EF3FE16350;
      a37 = &unk_46EF43E2E227;
      a38 = &unk_46EF43E2E270;
      a39 = sub_46EF3FE16B30;
      a40 = &unk_46EF43E2E242;
      a41 = &unk_46EF43E2E270;
      a42 = sub_46EF3FE16FB0;
      a43 = &unk_46EF43E2E2C0;
      a44 = &unk_46EF43E2E2D0;
      a45 = sub_46EF3FE17390;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E2F0;
      a48 = sub_46EF3FE193A0;
      a49 = &unk_46EF43E2E242;
      a50 = &unk_46EF43E2E2F0;
      a51 = sub_46EF3FE19B20;
      a52 = &unk_46EF43E2E354;
      a53 = &unk_46EF43E2E360;
      a54 = sub_46EF3FE19F80;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E380;
      a57 = sub_46EF3FE1D4A0;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E420;
      a60 = sub_46EF3FE1F2F0;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E4C0;
      a63 = sub_46EF3FE1F9A0;
      a64 = &unk_46EF43E455F0;
      STACK[0x430] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x438] = (unsigned __int64)sub_46EF3FE20B50;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            21);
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
