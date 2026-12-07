__int64 *__fastcall sub_46EF35C59060(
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
        void *a18,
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
  void *v67; // [rsp+248h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      v67 = &unk_46EF43E2EDE8;
      a5 = &unk_46EF43E2E23E;
      a6 = sub_46EF386E1580;
      a7 = &unk_46EF43E2E8F7;
      a8 = &unk_46EF43E314AC;
      a9 = sub_46EF386F6210;
      a10 = &unk_46EF43E2EDEE;
      a11 = &unk_46EF43E314AC;
      a12 = sub_46EF386F63D0;
      a13 = &unk_46EF43E2E612;
      a14 = &unk_46EF43E3F302;
      a15 = sub_46EF386F9400;
      a16 = &unk_46EF43E2E227;
      a17 = &unk_46EF43E2E229;
      a18 = &unk_46EF386FBDD0;
      a19 = &unk_46EF43E2E227;
      a20 = &unk_46EF43E2E591;
      a21 = sub_46EF386FBDE0;
      a22 = &unk_46EF43E2E227;
      a23 = &unk_46EF43E2E597;
      a24 = sub_46EF386FE250;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E5A0;
      a27 = sub_46EF386FE350;
      a28 = &unk_46EF43E2E227;
      a29 = &unk_46EF43E2E4C0;
      a30 = sub_46EF386FEF50;
      a31 = &unk_46EF43E2E227;
      a32 = &unk_46EF43E2E238;
      a33 = sub_46EF387001C0;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2E23E;
      a36 = sub_46EF38701080;
      a37 = &unk_46EF43E2E242;
      a38 = &unk_46EF43E2E250;
      a39 = sub_46EF38707AD0;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2E270;
      a42 = sub_46EF387082B0;
      a43 = &unk_46EF43E2E242;
      a44 = &unk_46EF43E2E270;
      a45 = sub_46EF38708730;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E2F0;
      a48 = sub_46EF38708B10;
      a49 = &unk_46EF43E2E242;
      a50 = &unk_46EF43E2E2F0;
      a51 = sub_46EF38709290;
      a52 = &unk_46EF43E2E354;
      a53 = &unk_46EF43E2E360;
      a54 = sub_46EF387096F0;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E380;
      a57 = sub_46EF3870CC10;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E420;
      a60 = sub_46EF3870EA20;
      a61 = &unk_46EF43E2E242;
      a62 = &unk_46EF43E2E4C0;
      a63 = sub_46EF3870F0A0;
      a64 = &unk_46EF43E3F310;
      STACK[0x430] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x438] = (unsigned __int64)sub_46EF38710250;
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
