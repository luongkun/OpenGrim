__int64 *__fastcall sub_46EF35BE2BB0(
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
        __int64 (__fastcall *a30)())
{
  __int64 *result; // rax
  __int64 v31; // rdx
  __int64 v32; // rsi
  void *v33; // [rsp+128h] [rbp+20h] BYREF

  result = a2;
  v31 = *a3;
  if ( *a3 != 0 )
  {
    v32 = *result;
    if ( *result != 0 )
    {
      v33 = &unk_46EF43E2F432;
      a5 = &unk_46EF43E2F439;
      a6 = sub_46EF37D1ADD0;
      a7 = &unk_46EF43E2F443;
      a8 = &unk_46EF43E2F450;
      a9 = sub_46EF37D1AF90;
      a10 = &unk_46EF43E2E75B;
      a11 = &unk_46EF43E2F470;
      a12 = sub_46EF37D1B0E0;
      a13 = &unk_46EF43E2E227;
      a14 = &unk_46EF43E2EC80;
      a15 = sub_46EF37D1CC10;
      a16 = &unk_46EF43E2E227;
      a17 = &unk_46EF43E2E591;
      a18 = sub_46EF37D1D3A0;
      a19 = &unk_46EF43E2E227;
      a20 = &unk_46EF43E2E597;
      a21 = sub_46EF37D1F680;
      a22 = &unk_46EF43E2E227;
      a23 = &unk_46EF43E2E5A0;
      a24 = sub_46EF37D1F780;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E4C0;
      a27 = sub_46EF37D20380;
      a28 = &unk_46EF43E2F490;
      a29 = &unk_46EF43E2E23E;
      a30 = sub_46EF37D215F0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v32 + 1720LL))(
                            v32,
                            v31,
                            &v33,
                            9);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v32 + 1824LL))(v32);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v32 + 128LL))(v32);
      }
    }
  }
  return result;
}
