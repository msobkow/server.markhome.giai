
// Description: Java 25 in-memory RAM DbIO implementation for TopDomain.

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
 *	InterNetRamTopDomainTable in-memory RAM DbIO implementation
 *	for TopDomain.
 */
public class InterNetRamTopDomainTable
	implements IInterNetTopDomainTable
{
	private IInterNetSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				InterNetBuffTopDomain > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				InterNetBuffTopDomain >();
	private Map< InterNetBuffTopDomainByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffTopDomain >> dictByTenantIdx
		= new HashMap< InterNetBuffTopDomainByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffTopDomain >>();
	private Map< InterNetBuffTopDomainByTldIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffTopDomain >> dictByTldIdx
		= new HashMap< InterNetBuffTopDomainByTldIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					InterNetBuffTopDomain >>();
	private Map< InterNetBuffTopDomainByNameIdxKey,
			InterNetBuffTopDomain > dictByNameIdx
		= new HashMap< InterNetBuffTopDomainByNameIdxKey,
			InterNetBuffTopDomain >();

	public InterNetRamTopDomainTable( IInterNetSchema argSchema ) {
		schema = argSchema;
	}

	public InterNetBuffTopDomain ensureRec(IInterNetTopDomain rec) {
		return (((InterNetBuffTopDomainFactoryService)(schema.getInterNetBuffFactory().getFactoryTopDomain())).ensureRec(rec));
	}

	@Override
	public IInterNetTopDomain createTopDomain( ISecureAuthorization Authorization,
		IInterNetTopDomain iBuff )
	{
		final String S_ProcName = "createTopDomain";
		
		InterNetBuffTopDomain Buff = (InterNetBuffTopDomain)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextTopDomainIdGen();
		Buff.setRequiredId( pkey );
		InterNetBuffTopDomainByTenantIdxKey keyTenantIdx = (InterNetBuffTopDomainByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		InterNetBuffTopDomainByTldIdxKey keyTldIdx = (InterNetBuffTopDomainByTldIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByTldIdxKey();
		keyTldIdx.setRequiredTldId( Buff.getRequiredTldId() );

		InterNetBuffTopDomainByNameIdxKey keyNameIdx = (InterNetBuffTopDomainByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByNameIdxKey();
		keyNameIdx.setRequiredTldId( Buff.getRequiredTldId() );
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"TopDomNameIdx",
				"TopDomNameIdx",
				keyNameIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Owner",
						"Owner",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTld().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTldId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"ParentTld",
						"ParentTld",
						"Tld",
						"Tld",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, InterNetBuffTopDomain > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffTopDomain >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, InterNetBuffTopDomain > subdictTldIdx;
		if( dictByTldIdx.containsKey( keyTldIdx ) ) {
			subdictTldIdx = dictByTldIdx.get( keyTldIdx );
		}
		else {
			subdictTldIdx = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffTopDomain >();
			dictByTldIdx.put( keyTldIdx, subdictTldIdx );
		}
		subdictTldIdx.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IInterNetTopDomain.CLASS_CODE) {
				InterNetBuffTopDomain retbuff = ((InterNetBuffTopDomain)(schema.getInterNetBuffFactory().getFactoryTopDomain().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IInterNetTopDomain readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamTopDomain.readDerived";
		IInterNetTopDomain buff;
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
	public IInterNetTopDomain lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamTopDomain.lockDerived";
		IInterNetTopDomain buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetTopDomain[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "InterNetRamTopDomain.readAllDerived";
		IInterNetTopDomain[] retList = new IInterNetTopDomain[ dictByPKey.values().size() ];
		Iterator< InterNetBuffTopDomain > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IInterNetTopDomain[] readDerivedByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "InterNetRamTopDomain.readDerivedByTenantIdx";
		InterNetBuffTopDomainByTenantIdxKey key = (InterNetBuffTopDomainByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByTenantIdxKey();

		key.setRequiredTenantId( TenantId );
		IInterNetTopDomain[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffTopDomain > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new IInterNetTopDomain[ subdictTenantIdx.size() ];
			Iterator< InterNetBuffTopDomain > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffTopDomain > subdictTenantIdx
				= new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffTopDomain >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new IInterNetTopDomain[0];
		}
		return( recArray );
	}

	@Override
	public IInterNetTopDomain[] readDerivedByTldIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TldId )
	{
		final String S_ProcName = "InterNetRamTopDomain.readDerivedByTldIdx";
		InterNetBuffTopDomainByTldIdxKey key = (InterNetBuffTopDomainByTldIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByTldIdxKey();

		key.setRequiredTldId( TldId );
		IInterNetTopDomain[] recArray;
		if( dictByTldIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffTopDomain > subdictTldIdx
				= dictByTldIdx.get( key );
			recArray = new IInterNetTopDomain[ subdictTldIdx.size() ];
			Iterator< InterNetBuffTopDomain > iter = subdictTldIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, InterNetBuffTopDomain > subdictTldIdx
				= new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffTopDomain >();
			dictByTldIdx.put( key, subdictTldIdx );
			recArray = new IInterNetTopDomain[0];
		}
		return( recArray );
	}

	@Override
	public IInterNetTopDomain readDerivedByNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TldId,
		String Name )
	{
		final String S_ProcName = "InterNetRamTopDomain.readDerivedByNameIdx";
		InterNetBuffTopDomainByNameIdxKey key = (InterNetBuffTopDomainByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByNameIdxKey();

		key.setRequiredTldId( TldId );
		key.setRequiredName( Name );
		IInterNetTopDomain buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetTopDomain readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "InterNetRamTopDomain.readDerivedByIdIdx() ";
		IInterNetTopDomain buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetTopDomain readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "InterNetRamTopDomain.readRec";
		IInterNetTopDomain buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetTopDomain.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetTopDomain lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IInterNetTopDomain buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IInterNetTopDomain.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IInterNetTopDomain[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "InterNetRamTopDomain.readAllRec";
		IInterNetTopDomain buff;
		ArrayList<IInterNetTopDomain> filteredList = new ArrayList<IInterNetTopDomain>();
		IInterNetTopDomain[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetTopDomain.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IInterNetTopDomain[0] ) );
	}

	@Override
	public IInterNetTopDomain readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "InterNetRamTopDomain.readRecByIdIdx() ";
		IInterNetTopDomain buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetTopDomain.CLASS_CODE ) ) {
			return( (IInterNetTopDomain)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IInterNetTopDomain[] readRecByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "InterNetRamTopDomain.readRecByTenantIdx() ";
		IInterNetTopDomain buff;
		ArrayList<IInterNetTopDomain> filteredList = new ArrayList<IInterNetTopDomain>();
		IInterNetTopDomain[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetTopDomain.CLASS_CODE ) ) {
				filteredList.add( (IInterNetTopDomain)buff );
			}
		}
		return( filteredList.toArray( new IInterNetTopDomain[0] ) );
	}

	@Override
	public IInterNetTopDomain[] readRecByTldIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TldId )
	{
		final String S_ProcName = "InterNetRamTopDomain.readRecByTldIdx() ";
		IInterNetTopDomain buff;
		ArrayList<IInterNetTopDomain> filteredList = new ArrayList<IInterNetTopDomain>();
		IInterNetTopDomain[] buffList = readDerivedByTldIdx( Authorization,
			TldId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IInterNetTopDomain.CLASS_CODE ) ) {
				filteredList.add( (IInterNetTopDomain)buff );
			}
		}
		return( filteredList.toArray( new IInterNetTopDomain[0] ) );
	}

	@Override
	public IInterNetTopDomain readRecByNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TldId,
		String Name )
	{
		final String S_ProcName = "InterNetRamTopDomain.readRecByNameIdx() ";
		IInterNetTopDomain buff = readDerivedByNameIdx( Authorization,
			TldId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IInterNetTopDomain.CLASS_CODE ) ) {
			return( (IInterNetTopDomain)buff );
		}
		else {
			return( null );
		}
	}

	public IInterNetTopDomain updateTopDomain( ISecureAuthorization Authorization,
		IInterNetTopDomain iBuff )
	{
		InterNetBuffTopDomain Buff = (InterNetBuffTopDomain)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		InterNetBuffTopDomain existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateTopDomain",
				"Existing record not found",
				"Existing record not found",
				"TopDomain",
				"TopDomain",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateTopDomain",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		InterNetBuffTopDomainByTenantIdxKey existingKeyTenantIdx = (InterNetBuffTopDomainByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		InterNetBuffTopDomainByTenantIdxKey newKeyTenantIdx = (InterNetBuffTopDomainByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		InterNetBuffTopDomainByTldIdxKey existingKeyTldIdx = (InterNetBuffTopDomainByTldIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByTldIdxKey();
		existingKeyTldIdx.setRequiredTldId( existing.getRequiredTldId() );

		InterNetBuffTopDomainByTldIdxKey newKeyTldIdx = (InterNetBuffTopDomainByTldIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByTldIdxKey();
		newKeyTldIdx.setRequiredTldId( Buff.getRequiredTldId() );

		InterNetBuffTopDomainByNameIdxKey existingKeyNameIdx = (InterNetBuffTopDomainByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByNameIdxKey();
		existingKeyNameIdx.setRequiredTldId( existing.getRequiredTldId() );
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		InterNetBuffTopDomainByNameIdxKey newKeyNameIdx = (InterNetBuffTopDomainByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByNameIdxKey();
		newKeyNameIdx.setRequiredTldId( Buff.getRequiredTldId() );
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateTopDomain",
					"TopDomNameIdx",
					"TopDomNameIdx",
					newKeyNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateTopDomain",
						"Owner",
						"Owner",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTld().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTldId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateTopDomain",
						"Container",
						"Container",
						"ParentTld",
						"ParentTld",
						"Tld",
						"Tld",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, InterNetBuffTopDomain > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByTenantIdx.get( existingKeyTenantIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTenantIdx.containsKey( newKeyTenantIdx ) ) {
			subdict = dictByTenantIdx.get( newKeyTenantIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffTopDomain >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByTldIdx.get( existingKeyTldIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTldIdx.containsKey( newKeyTldIdx ) ) {
			subdict = dictByTldIdx.get( newKeyTldIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, InterNetBuffTopDomain >();
			dictByTldIdx.put( newKeyTldIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteTopDomain( ISecureAuthorization Authorization,
		IInterNetTopDomain iBuff )
	{
		final String S_ProcName = "InterNetRamTopDomainTable.deleteTopDomain() ";
		InterNetBuffTopDomain Buff = (InterNetBuffTopDomain)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		InterNetBuffTopDomain existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteTopDomain",
				pkey );
		}
					schema.getTableTopProject().deleteTopProjectByTopDomainIdx( Authorization,
						existing.getRequiredId() );
		InterNetBuffTopDomainByTenantIdxKey keyTenantIdx = (InterNetBuffTopDomainByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		InterNetBuffTopDomainByTldIdxKey keyTldIdx = (InterNetBuffTopDomainByTldIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByTldIdxKey();
		keyTldIdx.setRequiredTldId( existing.getRequiredTldId() );

		InterNetBuffTopDomainByNameIdxKey keyNameIdx = (InterNetBuffTopDomainByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByNameIdxKey();
		keyNameIdx.setRequiredTldId( existing.getRequiredTldId() );
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, InterNetBuffTopDomain > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		subdict = dictByTldIdx.get( keyTldIdx );
		subdict.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

	}
	@Override
	public void deleteTopDomainByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		InterNetBuffTopDomain cur;
		LinkedList<InterNetBuffTopDomain> matchSet = new LinkedList<InterNetBuffTopDomain>();
		Iterator<InterNetBuffTopDomain> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffTopDomain> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffTopDomain)(schema.getTableTopDomain().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTopDomain( Authorization, cur );
		}
	}

	@Override
	public void deleteTopDomainByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTenantId )
	{
		InterNetBuffTopDomainByTenantIdxKey key = (InterNetBuffTopDomainByTenantIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteTopDomainByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteTopDomainByTenantIdx( ISecureAuthorization Authorization,
		IInterNetTopDomainByTenantIdxKey argKey )
	{
		InterNetBuffTopDomain cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffTopDomain> matchSet = new LinkedList<InterNetBuffTopDomain>();
		Iterator<InterNetBuffTopDomain> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffTopDomain> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffTopDomain)(schema.getTableTopDomain().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTopDomain( Authorization, cur );
		}
	}

	@Override
	public void deleteTopDomainByTldIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTldId )
	{
		InterNetBuffTopDomainByTldIdxKey key = (InterNetBuffTopDomainByTldIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByTldIdxKey();
		key.setRequiredTldId( argTldId );
		deleteTopDomainByTldIdx( Authorization, key );
	}

	@Override
	public void deleteTopDomainByTldIdx( ISecureAuthorization Authorization,
		IInterNetTopDomainByTldIdxKey argKey )
	{
		InterNetBuffTopDomain cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffTopDomain> matchSet = new LinkedList<InterNetBuffTopDomain>();
		Iterator<InterNetBuffTopDomain> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffTopDomain> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffTopDomain)(schema.getTableTopDomain().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTopDomain( Authorization, cur );
		}
	}

	@Override
	public void deleteTopDomainByNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTldId,
		String argName )
	{
		InterNetBuffTopDomainByNameIdxKey key = (InterNetBuffTopDomainByNameIdxKey)schema.getInterNetBuffFactory().getFactoryTopDomain().newByNameIdxKey();
		key.setRequiredTldId( argTldId );
		key.setRequiredName( argName );
		deleteTopDomainByNameIdx( Authorization, key );
	}

	@Override
	public void deleteTopDomainByNameIdx( ISecureAuthorization Authorization,
		IInterNetTopDomainByNameIdxKey argKey )
	{
		InterNetBuffTopDomain cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<InterNetBuffTopDomain> matchSet = new LinkedList<InterNetBuffTopDomain>();
		Iterator<InterNetBuffTopDomain> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<InterNetBuffTopDomain> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (InterNetBuffTopDomain)(schema.getTableTopDomain().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTopDomain( Authorization, cur );
		}
	}
}
