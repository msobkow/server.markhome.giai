
// Description: Java 25 in-memory RAM DbIO implementation for MimeType.

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2021-2027 Robert Pomedli rpomedli@tournamenthouse.com
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
 *	
 */

package server.markhome.giai.v1_1.internet.internetram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import com.tournamenthouse.mms.v1_1.movmemsys.movmemsys.*;
import server.markhome.giai.v1_1.secure.secure.buff.*;
import server.markhome.giai.v1_1.internet.internet.buff.*;
import com.tournamenthouse.mms.v1_1.movmemsys.movmemsys.buff.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import com.tournamenthouse.mms.v1_1.movmemsys.movmemsysobj.*;

/*
 *	InterNetRamMimeTypeTable in-memory RAM DbIO implementation
 *	for MimeType.
 */
public class InterNetRamMimeTypeTable
	implements IInterNetMimeTypeTable
{
	private IInterNetSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				InterNetBuffMimeType > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				InterNetBuffMimeType >();
	private Map< InterNetBuffMimeTypeByUNameIdxKey,
			InterNetBuffMimeType > dictByUNameIdx
		= new HashMap< InterNetBuffMimeTypeByUNameIdxKey,
			InterNetBuffMimeType >();

	public InterNetRamMimeTypeTable( IInterNetSchema argSchema ) {
		schema = argSchema;
	}

	public InterNetBuffMimeType ensureRec(IInterNetMimeType rec) {
		return (((InterNetBuffMimeTypeFactoryService)(schema.getInterNetBuffFactory().getFactoryMimeType())).ensureRec(rec));
	}

	@Override
	public IInterNetMimeType createMimeType( ISecureAuthorization Authorization,
		IInterNetMimeType iBuff )
	{
		final String S_ProcName = "createMimeType";
		
		InterNetBuffMimeType Buff = (InterNetBuffMimeType)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextMimeTypeIdGen();
		Buff.setRequiredMimeTypeId( pkey );
		InterNetBuffMimeTypeByUNameIdxKey keyUNameIdx = (InterNetBuffMimeTypeByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryMimeType().newByUNameIdxKey();
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"MimeTypeUNameIdx",
				"MimeTypeUNameIdx",
				keyUNameIdx );
		}

		// Validate foreign keys

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IInterNetMimeType.CLASS_CODE) {
				InterNetBuffMimeType retbuff = ((InterNetBuffMimeType)(schema.getInterNetBuffFactory().getFactoryMimeType().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IInterNetMimeType readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamMimeType.readDerived";
		IInterNetMimeType buff;
		if( PKey == null ) {
			return( null );
		}
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMimeType lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamMimeType.lockDerived";
		IInterNetMimeType buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMimeType[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "InterNetRamMimeType.readAllDerived";
		IInterNetMimeType[] retList = new IInterNetMimeType[ dictByPKey.values().size() ];
		Iterator< InterNetBuffMimeType > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IInterNetMimeType readDerivedByUNameIdx( ISecureAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "InterNetRamMimeType.readDerivedByUNameIdx";
		InterNetBuffMimeTypeByUNameIdxKey key = (InterNetBuffMimeTypeByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryMimeType().newByUNameIdxKey();

		key.setRequiredName( Name );
		IInterNetMimeType buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMimeType readDerivedByIdIdx( ISecureAuthorization Authorization,
		int MimeTypeId )
	{
		final String S_ProcName = "InterNetRamMimeType.readDerivedByIdIdx() ";
		IInterNetMimeType buff;
		if( dictByPKey.containsKey( MimeTypeId ) ) {
			buff = dictByPKey.get( MimeTypeId );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMimeType readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamMimeType.readRec";
		IInterNetMimeType buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetMimeType.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMimeType lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IInterNetMimeType buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetMimeType.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetMimeType[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "InterNetRamMimeType.readAllRec";
		IInterNetMimeType buff;
		ArrayList<IInterNetMimeType> filteredList = new ArrayList<IInterNetMimeType>();
		IInterNetMimeType[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetMimeType.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IInterNetMimeType[0] ) );
	}

	@Override
	public IInterNetMimeType readRecByIdIdx( ISecureAuthorization Authorization,
		int MimeTypeId )
	{
		final String S_ProcName = "InterNetRamMimeType.readRecByIdIdx() ";
		IInterNetMimeType buff = readDerivedByIdIdx( Authorization,
			MimeTypeId );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetMimeType.CLASS_CODE ) ) {
			return( (IInterNetMimeType)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IInterNetMimeType readRecByUNameIdx( ISecureAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "InterNetRamMimeType.readRecByUNameIdx() ";
		IInterNetMimeType buff = readDerivedByUNameIdx( Authorization,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetMimeType.CLASS_CODE ) ) {
			return( (IInterNetMimeType)buff );
		}
		else {
			return( null );
		}
	}

	public IInterNetMimeType updateMimeType( ISecureAuthorization Authorization,
		IInterNetMimeType iBuff )
	{
		InterNetBuffMimeType Buff = (InterNetBuffMimeType)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		InterNetBuffMimeType existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateMimeType",
				"Existing record not found",
				"Existing record not found",
				"MimeType",
				"MimeType",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateMimeType",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		InterNetBuffMimeTypeByUNameIdxKey existingKeyUNameIdx = (InterNetBuffMimeTypeByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryMimeType().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		InterNetBuffMimeTypeByUNameIdxKey newKeyUNameIdx = (InterNetBuffMimeTypeByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryMimeType().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateMimeType",
					"MimeTypeUNameIdx",
					"MimeTypeUNameIdx",
					newKeyUNameIdx );
			}
		}

		// Validate foreign keys

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, InterNetBuffMimeType > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteMimeType( ISecureAuthorization Authorization,
		IInterNetMimeType iBuff )
	{
		final String S_ProcName = "InterNetRamMimeTypeTable.deleteMimeType() ";
		InterNetBuffMimeType Buff = (InterNetBuffMimeType)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		InterNetBuffMimeType existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteMimeType",
				pkey );
		}
		InterNetBuffMimeTypeByUNameIdxKey keyUNameIdx = (InterNetBuffMimeTypeByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryMimeType().newByUNameIdxKey();
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, InterNetBuffMimeType > subdict;

		dictByPKey.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

	}
	@Override
	public void deleteMimeTypeByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		InterNetBuffMimeType cur;
		LinkedList<InterNetBuffMimeType> matchSet = new LinkedList<InterNetBuffMimeType>();
		Iterator<InterNetBuffMimeType> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffMimeType> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffMimeType)(schema.getTableMimeType().readDerivedByIdIdx( Authorization,
				cur.getRequiredMimeTypeId() ));
			deleteMimeType( Authorization, cur );
		}
	}

	@Override
	public void deleteMimeTypeByUNameIdx( ISecureAuthorization Authorization,
		String argName )
	{
		InterNetBuffMimeTypeByUNameIdxKey key = (InterNetBuffMimeTypeByUNameIdxKey)schema.getInterNetBuffFactory().getFactoryMimeType().newByUNameIdxKey();
		key.setRequiredName( argName );
		deleteMimeTypeByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteMimeTypeByUNameIdx( ISecureAuthorization Authorization,
		IInterNetMimeTypeByUNameIdxKey argKey )
	{
		InterNetBuffMimeType cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffMimeType> matchSet = new LinkedList<InterNetBuffMimeType>();
		Iterator<InterNetBuffMimeType> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffMimeType> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffMimeType)(schema.getTableMimeType().readDerivedByIdIdx( Authorization,
				cur.getRequiredMimeTypeId() ));
			deleteMimeType( Authorization, cur );
		}
	}
}
