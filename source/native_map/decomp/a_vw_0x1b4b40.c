__int64 *__fastcall sub_46EF35CA4B40(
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
        __int64 (__fastcall *a21)())
{
  __int64 *result; // rax
  __int64 v22; // rdx
  __int64 v23; // rsi
  void *v24; // [rsp+D8h] [rbp+20h] BYREF

  result = a2;
  v22 = *a3;
  if ( *a3 != 0 )
  {
    v23 = *result;
    if ( *result != 0 )
    {
      v24 = &unk_46EF43E2EF48;
      a5 = &unk_46EF43E2EF60;
      a6 = sub_46EF41E4D4B0;
      a7 = &unk_46EF43E2EF75;
      a8 = &unk_46EF43E2E713;
      a9 = sub_46EF41E4DF90;
      a10 = &unk_46EF43E2EF7E;
      a11 = &unk_46EF43E2EF90;
      a12 = sub_46EF41E4EAC0;
      a13 = &unk_46EF43E47062;
      a14 = &unk_46EF43E2E713;
      a15 = sub_46EF41E4F680;
      a16 = &unk_46EF43E47065;
      a17 = &unk_46EF43E2E713;
      a18 = sub_46EF41E4F780;
      a19 = &unk_46EF43E47068;
      a20 = &unk_46EF43E4706B;
      a21 = sub_46EF41E4F880;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v23 + 1720LL))(
                            v23,
                            v22,
                            &v24,
                            6);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v23 + 1824LL))(v23);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v23 + 128LL))(v23);
      }
    }
  }
  return result;
}
