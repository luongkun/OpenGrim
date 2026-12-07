__int64 *__fastcall sub_46EF35C01CB0(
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
      v67 = &unk_46EF43E2E1FF;
      a5 = &unk_46EF43E338E2;
      a6 = sub_46EF3BFBDF40;
      a7 = &unk_46EF43E2E8A2;
      a8 = &unk_46EF43E2E210;
      a9 = sub_46EF3BFC17D0;
      a10 = &unk_46EF43E2F344;
      a11 = &unk_46EF43E338EC;
      a12 = sub_46EF3BFC3760;
      a13 = &unk_46EF43E2E781;
      a14 = &unk_46EF43E2E210;
      a15 = sub_46EF3BFC6990;
      a16 = &unk_46EF43E2EDEE;
      a17 = &unk_46EF43E2E210;
      a18 = sub_46EF3BFC6D80;
      a19 = &unk_46EF43E2E85E;
      a20 = &unk_46EF43E2FF70;
      a21 = sub_46EF3BFC9020;
      a22 = &unk_46EF43E2E568;
      a23 = &unk_46EF43E2F350;
      a24 = sub_46EF3BFC9120;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E229;
      a27 = &unk_46EF3BFC9220;
      a28 = &unk_46EF43E2E227;
      a29 = &unk_46EF43E2E238;
      a30 = sub_46EF3BFC9230;
      a31 = &unk_46EF43E2E227;
      a32 = &unk_46EF43E2E23E;
      a33 = sub_46EF3BFCA0F0;
      a34 = &unk_46EF43E2E242;
      a35 = &unk_46EF43E2E250;
      a36 = sub_46EF3BFCAEC0;
      a37 = &unk_46EF43E2E227;
      a38 = &unk_46EF43E2E270;
      a39 = sub_46EF3BFCB6A0;
      a40 = &unk_46EF43E2E242;
      a41 = &unk_46EF43E2E270;
      a42 = sub_46EF3BFCBB20;
      a43 = &unk_46EF43E2E2C0;
      a44 = &unk_46EF43E2E2D0;
      a45 = sub_46EF3BFCBF00;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E2F0;
      a48 = sub_46EF3BFCDEE0;
      a49 = &unk_46EF43E2E242;
      a50 = &unk_46EF43E2E2F0;
      a51 = sub_46EF3BFCE660;
      a52 = &unk_46EF43E2E354;
      a53 = &unk_46EF43E2E360;
      a54 = sub_46EF3BFCEAC0;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E380;
      a57 = sub_46EF3BFD1FE0;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E420;
      a60 = sub_46EF3BFD3E00;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E4C0;
      a63 = sub_46EF3BFD4480;
      a64 = &unk_46EF43E33900;
      STACK[0x430] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x438] = (unsigned __int64)sub_46EF3BFD5630;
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
