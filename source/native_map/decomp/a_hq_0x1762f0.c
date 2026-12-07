__int64 *__fastcall sub_46EF35C662F0(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        void *a9,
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
        __int64 (__fastcall *a60)())
{
  __int64 *result; // rax
  __int64 v61; // rdx
  __int64 v62; // rsi
  void *v63; // [rsp+218h] [rbp+20h] BYREF

  result = a2;
  v61 = *a3;
  if ( *a3 != 0 )
  {
    v62 = *result;
    if ( *result != 0 )
    {
      v63 = &unk_46EF43E2F007;
      a5 = &unk_46EF43E3CB62;
      a6 = sub_46EF3A7D8C40;
      a7 = &unk_46EF43E2E227;
      a8 = &unk_46EF43E2E229;
      a9 = &unk_46EF3A7D9850;
      a10 = &unk_46EF43E2E227;
      a11 = &unk_46EF43E2EC80;
      a12 = sub_46EF3A7D9860;
      a13 = &unk_46EF43E2E227;
      a14 = &unk_46EF43E2E591;
      a15 = sub_46EF3A7DA070;
      a16 = &unk_46EF43E2E227;
      a17 = &unk_46EF43E2E597;
      a18 = sub_46EF3A7DC3B0;
      a19 = &unk_46EF43E2E227;
      a20 = &unk_46EF43E2E5A0;
      a21 = sub_46EF3A7DC4B0;
      a22 = &unk_46EF43E2E227;
      a23 = &unk_46EF43E2E4C0;
      a24 = sub_46EF3A7DD0B0;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E238;
      a27 = sub_46EF3A7DE320;
      a28 = &unk_46EF43E2E227;
      a29 = &unk_46EF43E2E23E;
      a30 = sub_46EF3A7DF1E0;
      a31 = &unk_46EF43E2E242;
      a32 = &unk_46EF43E2E250;
      a33 = sub_46EF3A7E4D10;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2E270;
      a36 = sub_46EF3A7E54F0;
      a37 = &unk_46EF43E2E242;
      a38 = &unk_46EF43E2E270;
      a39 = sub_46EF3A7E5970;
      a40 = &unk_46EF43E2E2C0;
      a41 = &unk_46EF43E2E2D0;
      a42 = sub_46EF3A7E5D50;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2E2F0;
      a45 = sub_46EF3A7E7D30;
      a46 = &unk_46EF43E2E242;
      a47 = &unk_46EF43E2E2F0;
      a48 = sub_46EF3A7E84B0;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E380;
      a51 = sub_46EF3A7E8910;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E420;
      a54 = sub_46EF3A7EA720;
      a55 = &unk_46EF43E2E242;
      a56 = &unk_46EF43E2E4C0;
      a57 = sub_46EF3A7EADA0;
      a58 = &unk_46EF43E40880;
      a59 = &unk_46EF43E2E23E;
      a60 = sub_46EF3A7EBF50;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v62 + 1720LL))(
                            v62,
                            v61,
                            &v63,
                            19);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v62 + 1824LL))(v62);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v62 + 128LL))(v62);
      }
    }
  }
  return result;
}
