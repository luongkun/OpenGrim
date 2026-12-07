__int64 *__fastcall sub_46EF35C6CF40(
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
        void *a30,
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
  void *v67; // [rsp+2B8h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      v67 = &unk_46EF43E2EDD2;
      a5 = &unk_46EF43E3E56C;
      a6 = sub_46EF3ACC2250;
      a7 = &unk_46EF43E2F344;
      a8 = &unk_46EF43E323B9;
      a9 = sub_46EF3ACCA890;
      a10 = &unk_46EF43E2EDEA;
      a11 = &unk_46EF43E41240;
      a12 = sub_46EF3ACD15C0;
      a13 = &unk_46EF43E2F344;
      a14 = &unk_46EF43E2E570;
      a15 = sub_46EF3ACE24F0;
      a16 = &unk_46EF43E2E75B;
      a17 = &unk_46EF43E2E570;
      a18 = sub_46EF3ACE4010;
      a19 = &unk_46EF43E41260;
      a20 = &unk_46EF43E41280;
      a21 = sub_46EF3ACF1180;
      a22 = &unk_46EF43E412A0;
      a23 = &unk_46EF43E412C0;
      a24 = sub_46EF3ACF1230;
      a25 = &unk_46EF43E412E0;
      a26 = &unk_46EF43E41300;
      a27 = sub_46EF3ACF24F0;
      a28 = &unk_46EF43E2E227;
      a29 = &unk_46EF43E2E229;
      a30 = &unk_46EF3ACF94E0;
      a31 = &unk_46EF43E2E227;
      a32 = &unk_46EF43E2E591;
      a33 = sub_46EF3ACF94F0;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2E597;
      a36 = sub_46EF3ACFB800;
      a37 = &unk_46EF43E2E227;
      a38 = &unk_46EF43E2E5A0;
      a39 = sub_46EF3ACFB900;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2E4C0;
      a42 = sub_46EF3ACFC500;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2E238;
      a45 = sub_46EF3ACFD770;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E23E;
      a48 = sub_46EF3ACFE630;
      a49 = &unk_46EF43E2E242;
      a50 = &unk_46EF43E2E250;
      a51 = sub_46EF3AD06AF0;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E270;
      a54 = sub_46EF3AD072D0;
      a55 = &unk_46EF43E2E242;
      a56 = &unk_46EF43E2E270;
      a57 = sub_46EF3AD07750;
      a58 = &unk_46EF43E2E2C0;
      a59 = &unk_46EF43E2E2D0;
      a60 = sub_46EF3AD07B30;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E2F0;
      a63 = sub_46EF3AD09B10;
      a64 = &unk_46EF43E2E242;
      STACK[0x4A0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x4A8] = (unsigned __int64)sub_46EF3AD0A290;
      STACK[0x4B0] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x4B8] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x4C0] = (unsigned __int64)sub_46EF3AD0A6F0;
      STACK[0x4C8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x4D0] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x4D8] = (unsigned __int64)sub_46EF3AD0DC10;
      STACK[0x4E0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x4E8] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x4F0] = (unsigned __int64)sub_46EF3AD0FA30;
      STACK[0x4F8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x500] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x508] = (unsigned __int64)sub_46EF3AD100B0;
      STACK[0x510] = (unsigned __int64)&unk_46EF43E41320;
      STACK[0x518] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x520] = (unsigned __int64)sub_46EF3AD11260;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            26);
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
