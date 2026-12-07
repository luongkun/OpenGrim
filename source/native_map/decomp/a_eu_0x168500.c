__int64 *__fastcall sub_46EF35C58500(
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
  void *v67; // [rsp+308h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      v67 = &unk_46EF43E2F342;
      a5 = &unk_46EF43E3F230;
      a6 = sub_46EF386CBBB0;
      a7 = &unk_46EF43E2F340;
      a8 = &unk_46EF43E2E713;
      a9 = sub_46EF386CBD30;
      a10 = &unk_46EF43E2E354;
      a11 = &unk_46EF43E2E564;
      a12 = sub_46EF386CBE30;
      a13 = &unk_46EF43E2E719;
      a14 = &unk_46EF43E3F241;
      a15 = sub_46EF386CBF30;
      a16 = &unk_46EF43E2E56E;
      a17 = &unk_46EF43E3AC66;
      a18 = sub_46EF386CC030;
      a19 = &unk_46EF43E2EDE8;
      a20 = &unk_46EF43E2E564;
      a21 = sub_46EF386CC130;
      a22 = &unk_46EF43E2E56C;
      a23 = &unk_46EF43E2E564;
      a24 = sub_46EF386CC230;
      a25 = &unk_46EF43E2E1FF;
      a26 = &unk_46EF43E2EF60;
      a27 = sub_46EF386CC330;
      a28 = &unk_46EF43E2E6CD;
      a29 = &unk_46EF43E3F24A;
      a30 = sub_46EF386CC430;
      a31 = &unk_46EF43E2E711;
      a32 = &unk_46EF43E3F259;
      a33 = sub_46EF386CC530;
      a34 = &unk_46EF43E2F33E;
      a35 = &unk_46EF43E3F259;
      a36 = sub_46EF386CC630;
      a37 = &unk_46EF43E2F4EC;
      a38 = &unk_46EF43E3F270;
      a39 = sub_46EF386CC730;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2E591;
      a42 = sub_46EF386CC830;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2E597;
      a45 = sub_46EF386CED30;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E5A0;
      a48 = sub_46EF386CEE30;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E4C0;
      a51 = sub_46EF386CFA30;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E238;
      a54 = sub_46EF386D0CA0;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E23E;
      a57 = sub_46EF386D1B60;
      a58 = &unk_46EF43E2E242;
      a59 = &unk_46EF43E2E250;
      a60 = sub_46EF386D2C20;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E270;
      a63 = sub_46EF386D3400;
      a64 = &unk_46EF43E2E242;
      STACK[0x4F0] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x4F8] = (unsigned __int64)sub_46EF386D3880;
      STACK[0x500] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x508] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x510] = (unsigned __int64)sub_46EF386D3C60;
      STACK[0x518] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x520] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x528] = (unsigned __int64)sub_46EF386D5C40;
      STACK[0x530] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x538] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x540] = (unsigned __int64)sub_46EF386D63C0;
      STACK[0x548] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x550] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x558] = (unsigned __int64)sub_46EF386D6820;
      STACK[0x560] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x568] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x570] = (unsigned __int64)sub_46EF386D9D40;
      STACK[0x578] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x580] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x588] = (unsigned __int64)sub_46EF386DBB60;
      STACK[0x590] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x598] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x5A0] = (unsigned __int64)sub_46EF386DC1E0;
      STACK[0x5A8] = (unsigned __int64)&unk_46EF43E3F290;
      STACK[0x5B0] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x5B8] = (unsigned __int64)sub_46EF386DD390;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            29);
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
