__int64 *__fastcall sub_46EF35C2CAB0(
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
        __int64 (__fastcall *a45)())
{
  __int64 *result; // rax
  __int64 v46; // rdx
  __int64 v47; // rsi
  void *v48; // [rsp+198h] [rbp+20h] BYREF

  result = a2;
  v46 = *a3;
  if ( *a3 != 0 )
  {
    v47 = *result;
    if ( *result != 0 )
    {
      v48 = &unk_46EF43E2E711;
      a5 = &unk_46EF43E37560;
      a6 = sub_46EF40A50AA0;
      a7 = &unk_46EF43E2E227;
      a8 = &unk_46EF43E2E238;
      a9 = sub_46EF40A519F0;
      a10 = &unk_46EF43E2E227;
      a11 = &unk_46EF43E2E23E;
      a12 = sub_46EF40A528B0;
      a13 = &unk_46EF43E2E242;
      a14 = &unk_46EF43E2E250;
      a15 = sub_46EF40A52F30;
      a16 = &unk_46EF43E2E227;
      a17 = &unk_46EF43E2E270;
      a18 = sub_46EF40A53710;
      a19 = &unk_46EF43E2E242;
      a20 = &unk_46EF43E2E270;
      a21 = sub_46EF40A53B90;
      a22 = &unk_46EF43E2E2C0;
      a23 = &unk_46EF43E2E2D0;
      a24 = sub_46EF40A53F70;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E2F0;
      a27 = sub_46EF40A55F80;
      a28 = &unk_46EF43E2E242;
      a29 = &unk_46EF43E2E2F0;
      a30 = sub_46EF40A56700;
      a31 = &unk_46EF43E2E354;
      a32 = &unk_46EF43E2E360;
      a33 = sub_46EF40A56B60;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2E380;
      a36 = sub_46EF40A5A080;
      a37 = &unk_46EF43E2E227;
      a38 = &unk_46EF43E2E420;
      a39 = sub_46EF40A5BEA0;
      a40 = &unk_46EF43E2E242;
      a41 = &unk_46EF43E2E4C0;
      a42 = sub_46EF40A5C520;
      a43 = &unk_46EF43E38A40;
      a44 = &unk_46EF43E2E23E;
      a45 = sub_46EF40A5D6D0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v47 + 1720LL))(
                            v47,
                            v46,
                            &v48,
                            14);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v47 + 1824LL))(v47);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v47 + 128LL))(v47);
      }
    }
  }
  return result;
}
